package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;

/**
 * <p>
 * Title: {@link BCcPromoActionTypeBudgetGroupNameCache}
 * </p>
 * <p>
 * Description: promo action type budget group name cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/13/2021 11:35 AM
 */
public class BCcPromoActionTypeBudgetGroupNameCache {

	private final Map<BCcPromoteActionTypeEO, String> promoActionTypeCacheMap;
	private final Map<BCcPromoteActionTypeGroupEO, String> promoActionTypeGroupCacheMap;

	/**
	 * @param aPromoteActionTypeBudgetGroupList promo action type budget group list
	 */
	public BCcPromoActionTypeBudgetGroupNameCache(List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		promoActionTypeCacheMap = aPromoteActionTypeBudgetGroupList.stream()
				.filter(aPromoteActionTypeBudgetGroupEO -> aPromoteActionTypeBudgetGroupEO.getPromoteActionType() != null)
				.collect(Collectors.toMap(
						BCcPromoteActionTypeBudgetGroupEO::getPromoteActionType,
						BCcPromoteActionTypeBudgetGroupEO::getPromoteActionTypeBudgetGroupName));

		promoActionTypeGroupCacheMap = aPromoteActionTypeBudgetGroupList.stream()
				.filter(aPromoteActionTypeBudgetGroupEO -> aPromoteActionTypeBudgetGroupEO.getPromoteActionTypeGroup() != null)
				.collect(Collectors.toMap(
						BCcPromoteActionTypeBudgetGroupEO::getPromoteActionTypeGroup,
						BCcPromoteActionTypeBudgetGroupEO::getPromoteActionTypeBudgetGroupName));
	}

	/**
	 * @param aPromoteActionEO promote action EO
	 * @return promo action type budget group name
	 */
	public String getPromoteActionTypeBudgetGroupName(BCcPromoteActionEO aPromoteActionEO) {

		BCcPromoteActionTypeEO promoteActionType = aPromoteActionEO.getPromoteActionType();
		String promoteActionTypeBudgetGroupName = promoActionTypeCacheMap.get(promoteActionType);

		if (promoteActionTypeBudgetGroupName != null) {
			return promoteActionTypeBudgetGroupName;
		}

		promoteActionTypeBudgetGroupName = promoActionTypeGroupCacheMap.get(promoteActionType.getPromoteActionTypeGroup());
		if (promoteActionTypeBudgetGroupName != null) {
			return promoteActionTypeBudgetGroupName;
		}

		promoteActionTypeBudgetGroupName = promoteActionType.getPromoteActionTypeName();

		promoActionTypeCacheMap.put(promoteActionType, promoteActionTypeBudgetGroupName);

		return promoteActionTypeBudgetGroupName;
	}
}
