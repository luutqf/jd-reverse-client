#!/usr/bin/env python3
"""本地静态服务：托管 docs/（含导出的 data/*.json）。

用法：python3 serve.py [--port 8877] [--host 127.0.0.1]
"""
import argparse
import functools
import http.server
import os
import socketserver

ROOT = os.path.dirname(os.path.abspath(__file__))
WEB = os.path.join(ROOT, 'docs')


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--port', type=int, default=8877)
    ap.add_argument('--host', default='127.0.0.1')
    args = ap.parse_args()
    handler = functools.partial(http.server.SimpleHTTPRequestHandler, directory=WEB)
    with socketserver.TCPServer((args.host, args.port), handler) as httpd:
        print(f'jd-reverse-client: http://{args.host}:{args.port}/')
        try:
            httpd.serve_forever()
        except KeyboardInterrupt:
            pass
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
