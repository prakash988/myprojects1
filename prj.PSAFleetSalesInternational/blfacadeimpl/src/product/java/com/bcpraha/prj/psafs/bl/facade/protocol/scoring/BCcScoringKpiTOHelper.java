package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdScoringKpiValueBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcScoringKpiTOHelper}
 * </p>
 * <p>
 * Description:Scoring Kpi TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 11-08-2023 12:52
 */
@Service
public class BCcScoringKpiTOHelper extends BCcCommonTOHelper {

	/**
	 * @param aScoringKpiValueBrowseViewOTO ScoringKpiValueBrowseViewOTO
	 * @param aScoringKpiValueItemList ScoringKpiValueItemList
	 * @param aScoringKpiValueItemCount ScoringKpiValueItemCount
	 * @param aScoringKpiValueCreationPermissionLevel ScoringKpiValueCreationPermissionLevel
	 * @param aScoringKpiValueListExportPermissionLevel ScoringKpiValueListExportPermissionLevel
	 * @return ScoringKpiValueBrowseViewOTO
	 */
	public BCigdScoringKpiValueBrowseViewOTO fillScoringKpiValueBrowseViewOTO(
			BCigdScoringKpiValueBrowseViewOTO aScoringKpiValueBrowseViewOTO,
			List<BCiScoringKpiValueItemOTO> aScoringKpiValueItemList,
			Long aScoringKpiValueItemCount,
			BCnPermissionLevel aScoringKpiValueCreationPermissionLevel,
			BCnPermissionLevel aScoringKpiValueListExportPermissionLevel) {

		fillBaseDataList(aScoringKpiValueBrowseViewOTO, aScoringKpiValueItemList, aScoringKpiValueItemCount);

		aScoringKpiValueBrowseViewOTO.setKpiValueCreationPermissionLevel(aScoringKpiValueCreationPermissionLevel);
		aScoringKpiValueBrowseViewOTO.setKpiValueListExportPermissionLevel(aScoringKpiValueListExportPermissionLevel);

		return aScoringKpiValueBrowseViewOTO;
	}

	/**
	 * @param aScoringKpiValueDetailOTO to fill
	 * @param aScoringKpiValueEO ScoringKpiValue
	 * @param aMarketFieldPermissionLevel PermissionLevel
	 * @param aScoringKpiValueModificationPermissionLevel PermissionLevel
	 * @param aScoringKpiValueDeletionPermissionLevel PermissionLevel
	 * @return Filled TO
	 */
	public BCigdScoringKpiValueDetailOTO fillScoringKpiValueDetailOTO(
			BCigdScoringKpiValueDetailOTO aScoringKpiValueDetailOTO,
			BCcScoringKpiValueEO aScoringKpiValueEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aScoringKpiValueModificationPermissionLevel,
			BCnPermissionLevel aScoringKpiValueDeletionPermissionLevel) {

		BCcScoringKpiEO scoringKpiEO = aScoringKpiValueEO.getScoringKpiVersion().getScoringKpi();

		fillMarketContextAwareOTO(aScoringKpiValueDetailOTO, scoringKpiEO.getMarket(), aMarketFieldPermissionLevel);

		aScoringKpiValueDetailOTO.setScoringKpiType(scoringKpiEO.getScoringKpiType());
		aScoringKpiValueDetailOTO.setScoringKpiValueId(aScoringKpiValueEO.getScoringKpiValueId());
		aScoringKpiValueDetailOTO.setVolumeFrom(aScoringKpiValueEO.getVolumeFrom());
		aScoringKpiValueDetailOTO.setVolumeTo(aScoringKpiValueEO.getVolumeTo());
		aScoringKpiValueDetailOTO.setPoints(aScoringKpiValueEO.getPoints());
		aScoringKpiValueDetailOTO.setChangeTimestamp(aScoringKpiValueEO.getChangeTimestamp());

		aScoringKpiValueDetailOTO.setScoringKpiValueModificationPermissionLevel(aScoringKpiValueModificationPermissionLevel);
		aScoringKpiValueDetailOTO.setScoringKpiValueDeletionPermissionLevel(aScoringKpiValueDeletionPermissionLevel);

		return aScoringKpiValueDetailOTO;
	}

	/**
	 * @param aScoringKpiValueDetailForNewOTO to fill
	 * @param aMarketEO Market
	 * @param aMarketFieldPermissionLevel PermissionLevel
	 * @param aScoringKpiValueModificationPermissionLevel PermissionLevel
	 * @param aScoringKpiValueDeletionPermissionLevel PermissionLevel
	 * @return Filled TO
	 */

	public BCigdScoringKpiValueDetailOTO fillScoringKpiValueDetailForNewOTO(
			BCigdScoringKpiValueDetailOTO aScoringKpiValueDetailForNewOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aScoringKpiValueModificationPermissionLevel,
			BCnPermissionLevel aScoringKpiValueDeletionPermissionLevel) {

		fillMarketContextAwareOTO(aScoringKpiValueDetailForNewOTO, aMarketEO, aMarketFieldPermissionLevel);

		aScoringKpiValueDetailForNewOTO.setScoringKpiValueId(null);
		aScoringKpiValueDetailForNewOTO.setScoringKpiType(null);
		aScoringKpiValueDetailForNewOTO.setPoints(null);
		aScoringKpiValueDetailForNewOTO.setVolumeFrom(null);
		aScoringKpiValueDetailForNewOTO.setVolumeTo(null);

		aScoringKpiValueDetailForNewOTO.setChangeTimestamp(null);

		aScoringKpiValueDetailForNewOTO.setScoringKpiValueDeletionPermissionLevel(aScoringKpiValueDeletionPermissionLevel);
		aScoringKpiValueDetailForNewOTO.setScoringKpiValueModificationPermissionLevel(aScoringKpiValueModificationPermissionLevel);
		aScoringKpiValueDetailForNewOTO.setMarketFieldPermissionLevel(aMarketFieldPermissionLevel);

		return aScoringKpiValueDetailForNewOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueValidationResultOTO}
	 *
	 * @param aScoringKpiValueDetailOTO TO to fill
	 * @param aVolumeFrom volume from
	 * @param aVolumeTo volume to
	 * @return filled TO
	 */
	public BCigdScoringKpiValueValidationResultOTO fillScoringKpiValueValidationResultOTO(
			BCigdScoringKpiValueValidationResultOTO aScoringKpiValueDetailOTO,
			Integer aVolumeFrom,
			Integer aVolumeTo) {

		aScoringKpiValueDetailOTO.setVolumeTo(aVolumeTo);
		aScoringKpiValueDetailOTO.setVolumeFrom(aVolumeFrom);

		return aScoringKpiValueDetailOTO;
	}

}
