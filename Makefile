.PHONY: data build install check clean

# 从 jd-reverse 导出数据到 assets
data:
	python3 export_data.py --repo ../jd-reverse

# 构建 Debug APK
build:
	./gradlew assembleDebug

# 安装到设备
install:
	./gradlew installDebug

# Python 语法检查
check:
	python3 -m py_compile export_data.py manage.py

clean:
	./gradlew clean
