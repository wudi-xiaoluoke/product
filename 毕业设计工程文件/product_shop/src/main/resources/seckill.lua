-- 秒杀券库存 Key (确保与Java代码中的命名一致)
local stockKey = "voucher:1"
-- 用户抢购记录 Key
local userKey = "voucher:user:" .. ARGV[1]
-- 用户 ID
local userId = ARGV[2]

-- 检查库存键是否存在
if redis.call('exists', stockKey) == 0 then
    redis.log(redis.LOG_WARNING, "库存键不存在: " .. stockKey)
    return 3  -- 库存键不存在
end

-- 检查用户是否已抢购
--if redis.call('sismember', userKey, userId) == 1 then
  --  return 2  -- 用户已抢购
--end

-- 检查库存
local stock = redis.call('get', stockKey)
if not stock or tonumber(stock) <= 0 then
    return 0  -- 库存不足
end

-- 扣减库存
redis.call('decr', stockKey)
-- 记录用户抢购记录
redis.call('sadd', userKey, userId)

return 1  -- 抢购成功
