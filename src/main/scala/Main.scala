// JavaFX の Application クラス（GUIアプリの土台）を使うための import
import javafx.application.Application
import javafx.event.{ActionEvent, EventHandler}
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.layout.StackPane
import javafx.stage.Stage

// Scala アプリのエントリーポイント
object Main extends App {

  // JavaFX アプリケーションを起動する
  // classOf[Main] は、下に定義されている class Main を指定している
  Application.launch(classOf[Main], args: _*)
}

// JavaFX の GUI アプリ本体
class Main extends Application {

  // アプリ起動時に自動で呼ばれるメソッド
  override def start(primaryStage: Stage): Unit = {

    // ボタンを作成
    val btn = new Button()

    // ボタンに表示する文字を設定
    btn.setText("押してね")

    // ボタンが押されたときの処理を設定
    btn.setOnAction(new EventHandler[ActionEvent] {

      // ボタンがクリックされたときに呼ばれる
      override def handle(event: ActionEvent): Unit = {
        // コンソールに文字を出力
        println("こんにちは")
      }
    })

    // レイアウト（部品を置く土台）を作成
    val root = new StackPane()

    // レイアウトにボタンを追加
    root.getChildren.add(btn)

    // シーン（画面）を作成（幅300、高さ250）
    val scene = new Scene(root, 300, 250)

    // ウィンドウのタイトルを設定
    primaryStage.setTitle("コンソールにこんにちはを出力")

    // ウィンドウにシーンをセット
    primaryStage.setScene(scene)

    // ウィンドウを表示
    primaryStage.show()
  }
}
