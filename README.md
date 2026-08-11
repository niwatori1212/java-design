# Java Design Patterns Study Workspace

Javaのデザインパターン学習用のリポジトリです。

## ディレクトリ構造

```text
java-design/
├── .gitignore          # *.class や out/ ディレクトリを除外設定
├── out/                # コンパイル後の .class ファイル出力フォルダ（自動作成）
├── hello-world/
│   └── HelloWorld.java # Java動作確認用
├── iterator/           # Iteratorパターン
│   ├── Aggregate.java
│   ├── Book.java
│   ├── BookShelf.java
│   ├── BookShelfIterator.java
│   ├── Iterator.java
│   └── Main.java
├── adapter/            # Adapterパターン
│   ├── Banner.java                 # Adaptee (適合される側)
│   ├── Print.java                  # Target (対象インターフェース)
│   ├── PrintBannerInheritance.java # Adapter (継承を使うクラス)
│   ├── PrintBannerDelegation.java  # Adapter (委譲を使うクラス)
│   └── Main.java                   # 動作確認用メインクラス
└── template_method/    # Template Methodパターン
    ├── AbstractDisplay.java # AbstractClass (処理の枠組みを定義する抽象クラス)
    ├── CharDisplay.java     # ConcreteClass (文字表示の具象クラス)
    ├── StringDisplay.java   # ConcreteClass (文字列表示の具象クラス)
    └── Main.java            # 動作確認用メインクラス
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

### 3. Adapter パターン
```bash
# コンパイル
javac -d out/adapter adapter/*.java

# 実行
java adapter/Main.java

```

### 4. Template Method パターン
```bash
# コンパイル
javac -d out/template_method template_method/*.java

# 実行
java template_method/Main.java

```
