# Java Design Patterns Study Workspace

Javaのデザインパターン学習用のリポジトリです。

## ディレクトリ構造

```text
java-design/
├── .gitignore          # *.class や out/ ディレクトリを除外設定
├── out/                # コンパイル後の .class ファイル出力フォルダ（自動作成）
├── hello-world/
│   └── HelloWorld.java # Java動作確認用
└── iterator/           # Iteratorパターン
    ├── Aggregate.java
    ├── Book.java
    ├── BookShelf.java
    ├── BookShelfIterator.java
    ├── Iterator.java
    └── Main.java
```

## コンパイルと実行方法

ソースフォルダに `.class` ファイルが混ざらないよう、`-d out/<パターン名>` オプションで `out/` ディレクトリ配下にコンパイル結果を出力します。

### 1. Hello World
```bash
# コンパイル (-d で出力先を指定)
javac -d out/hello-world hello-world/HelloWorld.java

# 実行
java  hello-world/HelloWorld.java

```

### 2. Iterator パターン
```bash
# コンパイル
javac -d out/iterator iterator/*.java

# 実行
java iterator/Main.java

```
