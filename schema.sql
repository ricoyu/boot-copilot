drop database if exists copilot_poem;

create database copilot_poem default character set utf8mb4 default collate utf8mb4_general_ci;

grant all on copilot_poem.* to copilot@'%' identified by '123456';
flush privileges;


use copilot_poem;

/*
 Navicat Premium Dump SQL


 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50742 (5.7.42-0ubuntu0.18.04.1)
 Source Host           : localhost:3306
 Source Schema         : poem_db

 Target Server Type    : MySQL
 Target Server Version : 50742 (5.7.42-0ubuntu0.18.04.1)
 File Encoding         : 65001

 Date: 18/02/2025 21:08:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for author
-- ----------------------------
DROP TABLE IF EXISTS `poet`;
CREATE TABLE `poet`  (
                         `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                         `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '作者姓名',
                         `dynasty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '朝代',
                         `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '作者简介',
                         PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '作者表' ROW_FORMAT = Dynamic;

INSERT INTO `poet` (`name`, `dynasty`, `description`) VALUES
                                                          ('李白', '唐代', '唐代著名浪漫主义诗人，被誉为“诗仙”。'),
                                                          ('杜甫', '唐代', '唐代著名现实主义诗人，被誉为“诗圣”。'),
                                                          ('白居易', '唐代', '唐代著名诗人，主张“文章合为时而著，歌诗合为事而作”。'),
                                                          ('苏轼', '宋代', '宋代著名文学家、书画家，唐宋八大家之一。'),
                                                          ('辛弃疾', '宋代', '宋代著名词人，豪放派代表人物。'),
                                                          ('李清照', '宋代', '宋代著名女词人，婉约派代表人物。'),
                                                          ('王之涣', '唐代', '唐代著名诗人，以边塞诗著称。'),
                                                          ('孟浩然', '唐代', '唐代著名山水田园诗人。'),
                                                          ('柳宗元', '唐代', '唐代著名文学家、哲学家，唐宋八大家之一。'),
                                                          ('陆游', '宋代', '宋代著名诗人，爱国诗人代表。'),
                                                          ('欧阳修', '宋代', '宋代著名文学家、史学家，唐宋八大家之一。'),
                                                          ('王安石', '宋代', '宋代著名政治家、文学家，唐宋八大家之一。'),
                                                          ('李商隐', '唐代', '唐代著名诗人，擅长写爱情诗和无题诗。'),
                                                          ('杜牧', '唐代', '唐代著名诗人，擅长写咏史诗。'),
                                                          ('王维', '唐代', '唐代著名诗人、画家，被誉为“诗佛”。'),
                                                          ('刘禹锡', '唐代', '唐代著名诗人，擅长写咏史诗和山水诗。'),
                                                          ('范仲淹', '宋代', '宋代著名政治家、文学家，以《岳阳楼记》闻名。'),
                                                          ('晏殊', '宋代', '宋代著名词人，婉约派代表人物。'),
                                                          ('秦观', '宋代', '宋代著名词人，婉约派代表人物。'),
                                                          ('黄庭坚', '宋代', '宋代著名诗人、书法家，江西诗派代表人物。');

-- ----------------------------
-- Records of author
-- ----------------------------

-- ----------------------------
-- Table structure for poem
-- ----------------------------
DROP TABLE IF EXISTS `poem`;
CREATE TABLE `poem`  (
                         `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                         `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '诗词标题',
                         `author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '作者',
                         `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '诗词内容',
                         `dynasty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '朝代',
                         `annotation` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '对诗词内容的解释说明',
                         `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                         `is_deleted` tinyint(1) NULL DEFAULT 0 COMMENT '逻辑删除标志（0：未删除，1：已删除）',
                         PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '古诗词表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of poem
-- ----------------------------
INSERT INTO `poem` VALUES (1, '静夜思', '李白', '床前明月光，疑是地上霜。举头望明月，低头思故乡。', '唐代', null, '2025-02-18 20:33:59', '2025-02-18 20:33:59', 0);
INSERT INTO `poem` VALUES (2, '登鹳雀楼', '王之涣', '白日依山尽，黄河入海流。欲穷千里目，更上一层楼。', '唐代', null, '2025-02-18 20:33:59', '2025-02-18 20:33:59', 0);
INSERT INTO `poem` VALUES (3, '春晓', '孟浩然', '春眠不觉晓，处处闻啼鸟。夜来风雨声，花落知多少。', '唐代', null, '2025-02-18 20:33:59', '2025-02-18 20:33:59', 0);
INSERT INTO `poem` VALUES (4, '江雪', '柳宗元', '千山鸟飞绝，万径人踪灭。孤舟蓑笠翁，独钓寒江雪。', '唐代', null, '2025-02-18 20:33:59', '2025-02-18 20:33:59', 0);
INSERT INTO `poem` VALUES (5, '望庐山瀑布', '李白', '日照香炉生紫烟，遥看瀑布挂前川。飞流直下三千尺，疑是银河落九天。', '唐代', null, '2025-02-18 20:33:59', '2025-02-18 20:33:59', 0);

-- 插入一首名为《破阵子》的词
INSERT INTO `poem` (`title`, `author`, `content`, `dynasty`, `create_time`, `update_time`, `is_deleted`) VALUES 
('破阵子', '辛弃疾', '醉里挑灯看剑，梦回吹角连营。八百里分麾下炙，五十弦翻塞外声，沙场秋点兵。马作的卢飞快，弓如霹雳弦惊。了却君王天下事，赢得生前身后名。可怜白发生！', '宋代', NOW(), NOW(), 0);

-- 插入另一首名为《永遇乐·京口北固亭怀古》的词
INSERT INTO `poem` (`title`, `author`, `content`, `dynasty`, `create_time`, `update_time`, `is_deleted`) VALUES 
('永遇乐·京口北固亭怀古', '辛弃疾', '千古江山，英雄无觅孙仲谋处。舞榭歌台，风流总被雨打风吹去。斜阳草树，寻常巷陌，人道寄奴曾住。想当年，金戈铁马，气吞万里如虎。元嘉草草，封狼居胥，赢得仓皇北顾。四十三年，望中犹记，烽火扬州路。可堪回首，佛狸祠下，一片神鸦社鼓。凭谁问：廉颇老矣，尚能饭否？', '宋代', NOW(), NOW(), 0);

INSERT INTO `poem` (`title`, `author`, `content`, `dynasty`, `create_time`, `update_time`, `is_deleted`) VALUES 
('水龙吟', '辛弃疾', '楚天千里清秋，水随天去秋无际。遥岑远目，献愁供恨，玉簪螺髻。落日楼头，断鸿声里，江南游子。把吴钩看了，栏杆拍遍，无人会，登临意。休说鲈鱼堪脍，尽西风，季鹰归未？求田问舍，怕应羞见，刘郎才气。可惜流年，忧愁风雨，树犹如此！倩何人唤取，红巾翠袖，揾英雄泪！', '宋代', NOW(), NOW(), 0);

INSERT INTO `poem` (`title`, `author`, `content`, `dynasty`, `create_time`, `update_time`, `is_deleted`) VALUES 
('贺新郎', '辛弃疾', '绿树听鹈鴂。更那堪、鹧鸪声住，杜鹃声切。啼到春归无寻处，苦恨芳菲都歇。算未抵、人间离别。马上琵琶关塞黑，更长门、翠辇辞金阙。看燕燕，送归妾。将军百战身名裂。向河梁、回头万里，故人长绝。易水萧萧西风冷，满座衣冠似雪。正壮士、悲歌未彻。啼鸟还知如许恨，料不啼清泪长啼血。谁共我，醉明月？', '宋代', NOW(), NOW(), 0);


INSERT INTO `poem` (`title`, `author`, `content`, `dynasty`, `create_time`, `update_time`, `is_deleted`) VALUES 
('静夜思', '李白', '床前明月光，疑是地上霜。举头望明月，低头思故乡。', '唐代', NOW(), NOW(), 0),
('春晓', '孟浩然', '春眠不觉晓，处处闻啼鸟。夜来风雨声，花落知多少。', '唐代', NOW(), NOW(), 0),
('赋得古原草送别', '白居易', '离离原上草，一岁一枯荣。野火烧不尽，春风吹又生。远芳侵古道，晴翠接荒城。又送王孙去，萋萋满别情。', '唐代', NOW(), NOW(), 0),
('登高', '杜甫', '风急天高猿啸哀，渚清沙白鸟飞回。无边落木萧萧下，不尽长江滚滚来。万里悲秋常作客，百年多病独登台。艰难苦恨繁霜鬓，潦倒新停浊酒杯。', '唐代', NOW(), NOW(), 0),
('江雪', '柳宗元', '千山鸟飞绝，万径人踪灭。孤舟蓑笠翁，独钓寒江雪。', '唐代', NOW(), NOW(), 0),
('相思', '王维', '红豆生南国，春来发几枝。愿君多采撷，此物最相思。', '唐代', NOW(), NOW(), 0),
('渡荆门送别', '李白', '渡远荆门外，来从楚国游。山随平野尽，江入大荒流。月下飞天镜，云生结海楼。仍怜故乡水，万里送行舟。', '唐代', NOW(), NOW(), 0),
('乌衣巷', '刘禹锡', '朱雀桥边野草花，乌衣巷口夕阳斜。旧时王谢堂前燕，飞入寻常百姓家。', '唐代', NOW(), NOW(), 0),
('赤壁怀古', '苏轼', '大江东去，浪淘尽，千古风流人物。故垒西边，人道是，三国周郎赤壁。乱石穿空，惊涛拍岸，卷起千堆雪。江山如画，一时多少豪杰。', '宋代', NOW(), NOW(), 0),
('雨霖铃·寒蝉凄切', '柳永', '寒蝉凄切，对长亭晚，骤雨初歇。都门帐饮无绪，留恋处，兰舟催发。执手相看泪眼，竟无语凝噎。念去去，千里烟波，暮霭沉沉楚天阔。', '宋代', NOW(), NOW(), 0);


INSERT INTO `copilot_poem`.`poem` (`title`, `author`, `content`, `dynasty`, `annotation`, `create_time`, `update_time`, `is_deleted`) VALUES
                                                                                                                                          ('山居秋暝', '王维', '空山新雨后，天气晚来秋。明月松间照，清泉石上流。竹喧归浣女，莲动下渔舟。随意春芳歇，王孙自可留。', '唐代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('泊秦淮', '杜牧', '烟笼寒水月笼沙，夜泊秦淮近酒家。商女不知亡国恨，隔江犹唱后庭花。', '唐代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('游子吟', '孟郊', '慈母手中线，游子身上衣。临行密密缝，意恐迟迟归。谁言寸草心，报得三春晖。', '唐代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('望岳', '杜甫', '岱宗夫如何？齐鲁青未了。造化钟神秀，阴阳割昏晓。荡胸生曾云，决眦入归鸟。会当凌绝顶，一览众山小。', '唐代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('黄鹤楼送孟浩然之广陵', '李白', '故人西辞黄鹤楼，烟花三月下扬州。孤帆远影碧空尽，唯见长江天际流。', '唐代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('过零丁洋', '文天祥', '辛苦遭逢起一经，干戈寥落四周星。山河破碎风飘絮，身世浮沉雨打萍。惶恐滩头说惶恐，零丁洋里叹零丁。人生自古谁无死？留取丹心照汗青。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('念奴娇·赤壁怀古', '苏轼', '大江东去，浪淘尽，千古风流人物。故垒西边，人道是、三国周郎赤壁。乱石穿空，惊涛拍岸，卷起千堆雪。江山如画，一时多少豪杰。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('卜算子·咏梅', '陆游', '驿外断桥边，寂寞开无主。已是黄昏独自愁，更著风和雨。无意苦争春，一任群芳妒。零落成泥碾作尘，只有香如故。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('钗头凤·红酥手', '陆游', '红酥手，黄縢酒，满城春色宫墙柳。东风恶，欢情薄。一怀愁绪，几年离索。错、错、错。春如旧，人空瘦，泪痕红浥鲛绡透。桃花落，闲池阁。山盟虽在，锦书难托。莫、莫、莫！', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('鹊桥仙·纤云弄巧', '秦观', '纤云弄巧，飞星传恨，银汉迢迢暗度。金风玉露一相逢，便胜却人间无数。柔情似水，佳期如梦，忍顾鹊桥归路。两情若是久长时，又岂在朝朝暮暮。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('浣溪沙·一曲新词酒一杯', '晏殊', '一曲新词酒一杯，去年天气旧亭台。夕阳西下几时回？无可奈何花落去，似曾相识燕归来。小园香径独徘徊。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('临江仙·滚滚长江东逝水', '杨慎', '滚滚长江东逝水，浪花淘尽英雄。是非成败转头空。青山依旧在，几度夕阳红。白发渔樵江渚上，惯看秋月春风。一壶浊酒喜相逢。古今多少事，都付笑谈中。', '明代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('菩萨蛮·书江西造口壁', '辛弃疾', '郁孤台下清江水，中间多少行人泪。西北望长安，可怜无数山。青山遮不住，毕竟东流去。江晚正愁余，山深闻鹧鸪。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('西江月·夜行黄沙道中', '辛弃疾', '明月别枝惊鹊，清风半夜鸣蝉。稻花香里说丰年，听取蛙声一片。七八个星天外，两三点雨山前。旧时茅店社林边，路转溪桥忽见。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('破阵子·为陈同甫赋壮词以寄之', '辛弃疾', '醉里挑灯看剑，梦回吹角连营。八百里分麾下炙，五十弦翻塞外声，沙场秋点兵。马作的卢飞快，弓如霹雳弦惊。了却君王天下事，赢得生前身后名。可怜白发生！', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('清平乐·村居', '辛弃疾', '茅檐低小，溪上青青草。醉里吴音相媚好，白发谁家翁媪？大儿锄豆溪东，中儿正织鸡笼。最喜小儿亡赖，溪头卧剥莲蓬。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('丑奴儿·书博山道中壁', '辛弃疾', '少年不识愁滋味，爱上层楼。爱上层楼，为赋新词强说愁。而今识尽愁滋味，欲说还休。欲说还休，却道天凉好个秋。', '宋代', NULL, NOW(), NOW(), 0),
                                                                                                                                          ('永遇乐·京口北固亭怀古', '辛弃疾', '千古江山，英雄无觅孙仲谋处。舞榭歌台，风流总被雨打风吹去。斜阳草树，寻常巷陌，人道寄奴曾住。想当年，金戈铁马，气吞万里如虎。元嘉草草，封狼居胥，赢得仓皇北顾。四十三年，望中犹记，烽火扬州路。可堪回首，佛狸祠下，一片神鸦社鼓。凭谁问：廉颇老矣，尚能饭否？', '宋代', NULL, NOW(), NOW(), 0);

SET FOREIGN_KEY_CHECKS = 1;
