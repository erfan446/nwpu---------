# 就业咨询预约系统

## 简介
本系统用于高校学生预约校内外咨询师进行一对一就业与职业规划指导，支持控制台交互与图形界面两种方式。启动时自动从 `info.csv` 加载咨询师与咨询室数据，可创建学生、预约咨询、完善咨询记录，并将所有记录导出为 JSON / XML / TXT 三种格式。

## 运行
编译后缺省启动 GUI：
```
javac -encoding UTF-8 -cp src/main/java -d out $(dir /b /s src\main\java\*.java)
java -cp out com.university.consult.Main
```
控制台模式：
```
java -cp out com.university.consult.Main console
```

## info.csv 格式示例
```
OWN_CONSULTANT,身份证号,姓名,电话,学校,简介
COMPANY_CONSULTANT,身份证号,姓名,电话,单位,简介
ROOM,编号,校区(友谊/长安),楼宇,房间号
```

## 导出
执行菜单或 GUI 导出后生成 `consult_records.json` / `consult_records.xml` / `consult_records.txt` 文件。TXT 采用下划线分隔：`id_咨询师_学生_咨询室_开始_结束_问题_结论`。

## UML
类图位于 `classdiagram.puml`，可使用 PlantUML 渲染。

## 说明
为简化依赖，JSON/XML 序列化为手工拼接。实际生产可替换为 Jackson / JAXB 等库。
