package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.annotation.PlEnum;


/**
 * <p>Title: {@link BCnTrophyAwardType}</p>
 * <p>Description: Trophy award type</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 9.11.2011 13:41:41
 * @version $Rev: 1523 $
 *
 */

@PlEnum
(generateConstants=true)
public enum BCnTrophyAwardType {
	POINTS,
	COINS,
	BONUS,
	PRESENT,
	LOTTERY_TICKETS
}