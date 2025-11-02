package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCigdSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCigdSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcSubSubChannelTOHelper}
 * </p>
 * <p>
 * Description: Sub sub channel TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 10:09
 */
@Service
public class BCcSubSubChannelTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSubSubChannelBrowseViewOTO}
	 *
	 * @param aSubSubChannelBrowseViewOTO sub sub channel browse view OTO
	 * @param aSubSubChannelItemList sub sub channel browse data
	 * @param aTotalCount total count
	 * @param aSubSubChannelCreationPermissionLevel permission level
	 * @param aSubSubChannelListExportPermissionLevel permission level
	 * @return filled sub sub channel OTO
	 */
	public BCigdSubSubChannelBrowseViewOTO fillSubSubChannelBrowseViewOTO(
			BCigdSubSubChannelBrowseViewOTO aSubSubChannelBrowseViewOTO,
			List<BCiSubSubChannelItemOTO> aSubSubChannelItemList,
			Long aTotalCount,
			BCnPermissionLevel aSubSubChannelCreationPermissionLevel,
			BCnPermissionLevel aSubSubChannelListExportPermissionLevel) {

		fillBaseDataList(aSubSubChannelBrowseViewOTO, aSubSubChannelItemList, aTotalCount);

		aSubSubChannelBrowseViewOTO.setSubSubChannelCreationPermissionLevel(aSubSubChannelCreationPermissionLevel);
		aSubSubChannelBrowseViewOTO.setSubSubChannelListExportPermissionLevel(aSubSubChannelListExportPermissionLevel);

		return aSubSubChannelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSubSubChannelDetailOTO}
	 *
	 * @param aSubSubChannelDetailOTO TO to fill
	 * @param aSubSubChannelEO Source data
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aSubSubChannelCodeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aSubSubChannelModificationPermissionLevel Permission level
	 * @param aSubSubChannelDeletionPermissionLevel Permission level
	 * @param aSubSubChannelTerminationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdSubSubChannelDetailOTO fillSubSubChannelDetailOTO(
			BCigdSubSubChannelDetailOTO aSubSubChannelDetailOTO,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelCodeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelModificationPermissionLevel,
			BCnPermissionLevel aSubSubChannelDeletionPermissionLevel,
			BCnPermissionLevel aSubSubChannelTerminationPermissionLevel) {

		fillMarketContextAwareOTO(aSubSubChannelDetailOTO, aSubSubChannelEO.getMarket(), aMarketFieldPermissionLevel);

		aSubSubChannelDetailOTO.setSubSubChannelId(aSubSubChannelEO.getSubSubChannelId());
		aSubSubChannelDetailOTO.setSubSubChannelCode(aSubSubChannelEO.getSubSubChannelCode());
		aSubSubChannelDetailOTO.setSubSubChannelName(aSubSubChannelEO.getSubSubChannelName());
		aSubSubChannelDetailOTO.setValidSince(aSubSubChannelEO.getValidSince());
		aSubSubChannelDetailOTO.setValidUntil(aSubSubChannelEO.getValidUntil());
		aSubSubChannelDetailOTO.setActive(aSubSubChannelEO.isActive());

		aSubSubChannelDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aSubSubChannelDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aSubSubChannelDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aSubSubChannelDetailOTO.setMaximalValidUntil(aMaximalValidUntil);

		aSubSubChannelDetailOTO.setChangeTimestamp(aSubSubChannelEO.getChangeTimestamp());

		aSubSubChannelDetailOTO.setSubSubChannelCodeFieldPermissionLevel(aSubSubChannelCodeFieldPermissionLevel);
		aSubSubChannelDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aSubSubChannelDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelModificationPermissionLevel(aSubSubChannelModificationPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelDeletionPermissionLevel(aSubSubChannelDeletionPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelTerminationPermissionLevel(aSubSubChannelTerminationPermissionLevel);

		return aSubSubChannelDetailOTO;
	}

	/**
	 * Fills {@link BCiSubSubChannelDetailOTO}
	 *
	 * @param aSubSubChannelDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aSubSubChannelCodeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aSubSubChannelModificationPermissionLevel Permission level
	 * @param aSubSubChannelDeletionPermissionLevel Permission level
	 * @param aSubSubChannelTerminationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdSubSubChannelDetailOTO fillSubSubChannelDetailOTOForNew(
			BCigdSubSubChannelDetailOTO aSubSubChannelDetailOTO,
			BCcMarketEO aMarketEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelCodeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelModificationPermissionLevel,
			BCnPermissionLevel aSubSubChannelDeletionPermissionLevel,
			BCnPermissionLevel aSubSubChannelTerminationPermissionLevel) {

		fillMarketContextAwareOTO(
				aSubSubChannelDetailOTO,
				aMarketEO,
				aMarketFieldPermissionLevel);

		aSubSubChannelDetailOTO.setSubSubChannelId(null);
		aSubSubChannelDetailOTO.setSubSubChannelCode(null);
		aSubSubChannelDetailOTO.setSubSubChannelName(null);
		aSubSubChannelDetailOTO.setValidSince(null);
		aSubSubChannelDetailOTO.setValidUntil(null);
		aSubSubChannelDetailOTO.setActive(false);

		aSubSubChannelDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aSubSubChannelDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aSubSubChannelDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aSubSubChannelDetailOTO.setMaximalValidUntil(aMaximalValidUntil);

		aSubSubChannelDetailOTO.setChangeTimestamp(null);

		aSubSubChannelDetailOTO.setSubSubChannelCodeFieldPermissionLevel(aSubSubChannelCodeFieldPermissionLevel);
		aSubSubChannelDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aSubSubChannelDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelModificationPermissionLevel(aSubSubChannelModificationPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelDeletionPermissionLevel(aSubSubChannelDeletionPermissionLevel);
		aSubSubChannelDetailOTO.setSubSubChannelTerminationPermissionLevel(aSubSubChannelTerminationPermissionLevel);

		return aSubSubChannelDetailOTO;
	}
}
