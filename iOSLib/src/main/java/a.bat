@echo off
:: 设置字符集为 UTF-8，防止中文乱码
chcp 65001 >nul

:: 定义包路径和包名
set "PACKAGE_DIR=cn\hughlancaster\ioslib\ui\components"
set "PACKAGE_NAME=cn.hughlancaster.ioslib.ui.components"

echo [iOS 26 Compose Lib] 正在创建包目录: %PACKAGE_DIR%
if not exist "%PACKAGE_DIR%" (
    mkdir "%PACKAGE_DIR%"
)

echo[iOS 26 Compose Lib] 正在生成 Kotlin 组件文件...

:: 定义需要生成的所有组件列表
set COMPONENTS=IOSSurface LiquidGlassModifier IOSButton IOSSwitch IOSSlider IOSSegmentedControl IOSTextField IOSSearchBar IOSProgressIndicator IOSDialog IOSActionSheet IOSNavigationBar IOSTabBar IOSList IOSListItem IOSContextMenu IOSPicker IOSDatePicker

:: 循环创建每个文件并写入初始代码
for %%F in (%COMPONENTS%) do (
    echo package %PACKAGE_NAME% > "%PACKAGE_DIR%\%%F.kt"
    echo. >> "%PACKAGE_DIR%\%%F.kt"
    echo import androidx.compose.runtime.Composable >> "%PACKAGE_DIR%\%%F.kt"
    echo. >> "%PACKAGE_DIR%\%%F.kt"
    echo // TODO: Implement %%F for iOS 26 style >> "%PACKAGE_DIR%\%%F.kt"
    echo 创建完成: %%F.kt
)

echo.
echo [成功] 所有组件文件已成功创建！
pause