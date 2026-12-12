# Porcelain Angel (白瓷天使) — NeoForge 1.21.1 + GeckoLib 4

同步升級 **256×256 細部化無五官白瓷雕塑模型** 的 Minecraft NeoForge 1.21.1 模組專案包，內建 GitHub Actions 自動編譯流程。

## 專案亮點 (v1.2.0)
- **256×256 高解析貼圖 (`textures/entity/angel_porcelain.png`)**：溫潤骨瓷釉面光澤、金屬拉絲金光環與豎琴、細緻羽軸飛羽紋理。
- **細部化無五官雕塑模型 (`geo/entity/angel_porcelain.geo.json`)**：
  - 共軸無縫臉部曲面（額頭、太陽穴斜切、顴骨、V 型下顎與微收下巴尖，完全無五官）。
  - 修正手臂與白瓷雙手關節，自然扶握金色豎琴。
  - 單側 28 片四層羽翼（肩胛羽冠、11 片初級飛羽、8 片次級飛羽、6 片覆羽）。
- **完整實體與 3D 雕塑物品**：
  - **白瓷天使實體 (`angelporcelain:porcelain_angel`)**：支援懸浮待機、振翅滑行、金色光環緩慢旋轉；對實體 `Shift + 右鍵` 可切換「靜止雕像模式 / 自由活動模式」。
  - **白瓷天使雕像物品 (`angelporcelain:porcelain_angel_statue`)**：手持與物品欄皆為完整 3D 模型渲染，右鍵方塊即可放置天使（`Shift + 右鍵` 直接以靜止雕像狀態放置）。
- **Blockbench 原始專案備份**：`blockbench_source/angel_porcelain.bbmodel` 可隨時用 Blockbench 開啟微調。

## GitHub Actions 自動編譯步驟
1. 將本資料夾內的所有檔案上傳至你的 GitHub 儲存庫根目錄（確保 `.github/workflows/build.yml` 位於儲存庫根目錄下）。
2. 推送（Push）至 GitHub 後，點選儲存庫上方的 **Actions** 分頁。
3. 等待 `Build Porcelain Angel NeoForge 1.21.1 Mod` 執行完成（約 2～3 分鐘）。
4. 點進該次執行紀錄，在最下方的 **Artifacts** 下載 `angelporcelain-neoforge-1.21.1-v1.2.0`，解壓縮後將 `.jar` 放入遊戲的 `mods/` 資料夾（需搭配對應版本的 GeckoLib 1.21.1）。
