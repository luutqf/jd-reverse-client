.PHONY: sync data serve check lint

# 从 jd-reverse 同步还原后的 Java 源码
sync:
	./scripts/sync_readable.sh ../jd-reverse

# 导出仪表盘数据（读取 ../jd-reverse + 本地 readable/）
data:
	python3 export_data.py --repo ../jd-reverse

# 本地启动客户端
serve:
	python3 serve.py

# Java 语法检查
check:
	./scripts/check_java.sh

# Python 语法检查
lint:
	python3 -m py_compile export_data.py serve.py manage.py
