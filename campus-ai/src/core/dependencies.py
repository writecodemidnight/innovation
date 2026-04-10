"""依赖注入模块"""

from typing import Annotated
from fastapi import Depends, Header, HTTPException, status
from loguru import logger

# 依赖项将在此定义
# 例如：认证依赖、数据库会话依赖等