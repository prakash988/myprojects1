package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdTocTextBlockPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;

/**
 * <p>
 * Title: {@link BCcTocTextBlockTOHelper}
 * </p>
 * <p>
 * Description: Toc Text Block TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 10:33
 */
@Service
public class BCcTocTextBlockTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiTocTextBlockBrowseViewOTO}
	 *
	 * @param aTocTextBlockBrowseViewOTO TO to fill
	 * @param aTocTextBlockItemList toc text block item list
	 * @param aTocTextBlockItemCount toc text block item count
	 * @param aTocTextBlockCreationPermissionLevel toc text block creation permission level
	 * @param aTocTextBlockExportListPermissionLevel toc text block export list permission level
	 * @return filled TO
	 */
	public BCigdTocTextBlockBrowseViewOTO fillTocTextBlockBrowseViewOTO(
			BCigdTocTextBlockBrowseViewOTO aTocTextBlockBrowseViewOTO,
			List<BCiTocTextBlockItemOTO> aTocTextBlockItemList,
			Long aTocTextBlockItemCount,
			BCnPermissionLevel aTocTextBlockCreationPermissionLevel,
			BCnPermissionLevel aTocTextBlockExportListPermissionLevel) {

		aTocTextBlockBrowseViewOTO.setData(aTocTextBlockItemList);
		aTocTextBlockBrowseViewOTO.setTotalCount(aTocTextBlockItemCount);
		aTocTextBlockBrowseViewOTO.setTocTextBlockCreationPermissionLevel(aTocTextBlockCreationPermissionLevel);
		aTocTextBlockBrowseViewOTO.setTocTextBlockExportListPermissionLevel(aTocTextBlockExportListPermissionLevel);

		return aTocTextBlockBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiTocTextBlockDetailOTO}
	 *
	 * @param aTocTextBlockDetailOTO TO to fill
	 * @param aTocTextBlockEO toc text block eo
	 * @param aMaxTocTextSize max toc text size
	 * @param aTocTextBlockCreationPermissionLevel toc text block creation permission level
	 * @param aTocTextBlockModificationPermissionLevel toc text block modification permission level
	 * @param aTocTextBlockCopyingPermissionLevel toc text block copying permission level
	 * @param aTocTextBlockDeletionPermissionLevel toc text block deletion permission level
	 * @param aViewTocTextBlockPromoteActionListPermissionLevel toc text block promote action list viewing permission level
	 * @param aTocCategoryFieldPermissionLevel toc category field permission level
	 * @param aIsForInternalFieldPermissionLevel is for internal field permission level
	 * @param aIsForDealerFieldPermissionLevel is for dealer field permission level
	 * @param aIsForCustomerFieldPermissionLevel is for customer field permission level
	 * @param aFormattedTextFieldPermissionLevel formatted text field permission level
	 * @param aIsImportantFieldPermissionLevel is important field permission level
	 * @return filled TO
	 */
	public BCigdTocTextBlockDetailOTO fillTocTextBlockDetailOTO(
			BCigdTocTextBlockDetailOTO aTocTextBlockDetailOTO,
			BCcTocTextBlockEO aTocTextBlockEO,
			Integer aMaxTocTextSize,
			BCnPermissionLevel aTocTextBlockCreationPermissionLevel,
			BCnPermissionLevel aTocTextBlockModificationPermissionLevel,
			BCnPermissionLevel aTocTextBlockCopyingPermissionLevel,
			BCnPermissionLevel aTocTextBlockDeletionPermissionLevel,
			BCnPermissionLevel aViewTocTextBlockPromoteActionListPermissionLevel,
			BCnPermissionLevel aTocCategoryFieldPermissionLevel,
			BCnPermissionLevel aIsForInternalFieldPermissionLevel,
			BCnPermissionLevel aIsForDealerFieldPermissionLevel,
			BCnPermissionLevel aIsForCustomerFieldPermissionLevel,
			BCnPermissionLevel aFormattedTextFieldPermissionLevel,
			BCnPermissionLevel aIsImportantFieldPermissionLevel) {

		BCcTocCategoryEO tocCategoryEO = aTocTextBlockEO.getTocCategory();

		aTocTextBlockDetailOTO.setTocTextBlockId(aTocTextBlockEO.getTocTextBlockId());
		aTocTextBlockDetailOTO.setTocTextBlockCode(aTocTextBlockEO.getTocTextBlockCode());
		aTocTextBlockDetailOTO.setTocCategory(fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				tocCategoryEO.getTocCategoryId(),
				tocCategoryEO.getCategoryName()));
		aTocTextBlockDetailOTO.setKeyword(aTocTextBlockEO.getKeyword());
		aTocTextBlockDetailOTO.setActive(aTocTextBlockEO.isActive());
		aTocTextBlockDetailOTO.setUsed(!aTocTextBlockEO.getPromoteActionTocTextBlockCollection().isEmpty());
		aTocTextBlockDetailOTO.setForInternal(aTocTextBlockEO.isForInternal());
		aTocTextBlockDetailOTO.setForDealer(aTocTextBlockEO.isForDealer());
		aTocTextBlockDetailOTO.setForCustomer(aTocTextBlockEO.isForCustomer());
		aTocTextBlockDetailOTO.setFormattedText(aTocTextBlockEO.getFormattedText());
		aTocTextBlockDetailOTO.setImportant(aTocTextBlockEO.isImportant());

		aTocTextBlockDetailOTO.setCreatedByUserName(resolveDisplayName(aTocTextBlockEO.getCreatedBy()));
		aTocTextBlockDetailOTO.setCreatedAt(aTocTextBlockEO.getCreatedAt());
		aTocTextBlockDetailOTO.setChangedByUserName(resolveDisplayName(aTocTextBlockEO.getChangedBy()));
		aTocTextBlockDetailOTO.setChangedAt(aTocTextBlockEO.getChangedAt());

		aTocTextBlockDetailOTO.setChangeTimestamp(aTocTextBlockEO.getChangeTimestamp());

		aTocTextBlockDetailOTO.setMaxTocTextBlockSize(aMaxTocTextSize);

		aTocTextBlockDetailOTO.setTocTextBlockCreationPermissionLevel(aTocTextBlockCreationPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockModificationPermissionLevel(aTocTextBlockModificationPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockCopyingPermissionLevel(aTocTextBlockCopyingPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockDeletionPermissionLevel(aTocTextBlockDeletionPermissionLevel);
		aTocTextBlockDetailOTO.setViewTocTextBlockPromoteActionListPermissionLevel(aViewTocTextBlockPromoteActionListPermissionLevel);

		aTocTextBlockDetailOTO.setTocCategoryFieldPermissionLevel(aTocCategoryFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForInternalFieldPermissionLevel(aIsForInternalFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForDealerFieldPermissionLevel(aIsForDealerFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForCustomerFieldPermissionLevel(aIsForCustomerFieldPermissionLevel);
		aTocTextBlockDetailOTO.setFormattedTextFieldPermissionLevel(aFormattedTextFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsImportantFieldPermissionLevel(aIsImportantFieldPermissionLevel);

		return aTocTextBlockDetailOTO;
	}

	/**
	 * Fills {@link BCiTocTextBlockDetailOTO} for new
	 *
	 * @param aTocTextBlockDetailOTO TO to fill
	 * @param aSourceTocTextBlockEO source toc text block EO
	 * @param aMaxTocTextSize max toc text size
	 * @param aTocTextBlockCreationPermissionLevel toc text block creation permission level
	 * @param aTocTextBlockModificationPermissionLevel toc text block modification permission level
	 * @param aTocTextBlockCopyingPermissionLevel toc text block copying permission level
	 * @param aTocTextBlockDeletionPermissionLevel toc text block deletion permission level
	 * @param aViewTocTextBlockPromoteActionListPermissionLevel toc text block promote action list viewing permission level
	 * @param aTocCategoryFieldPermissionLevel toc category field permission level
	 * @param aIsForInternalFieldPermissionLevel is for internal field permission level
	 * @param aIsForDealerFieldPermissionLevel is for dealer field permission level
	 * @param aIsForCustomerFieldPermissionLevel is for customer field permission level
	 * @param aFormattedTextFieldPermissionLevel formatted text field permission level
	 * @param aIsImportantFieldPermissionLevel is important field permission level
	 * @return filled TO
	 */
	public BCigdTocTextBlockDetailOTO fillTocTextBlockDetailOTOForNew(
			BCigdTocTextBlockDetailOTO aTocTextBlockDetailOTO,
			BCcTocTextBlockEO aSourceTocTextBlockEO,
			Integer aMaxTocTextSize,
			BCnPermissionLevel aTocTextBlockCreationPermissionLevel,
			BCnPermissionLevel aTocTextBlockModificationPermissionLevel,
			BCnPermissionLevel aTocTextBlockCopyingPermissionLevel,
			BCnPermissionLevel aTocTextBlockDeletionPermissionLevel,
			BCnPermissionLevel aViewTocTextBlockPromoteActionListPermissionLevel,
			BCnPermissionLevel aTocCategoryFieldPermissionLevel,
			BCnPermissionLevel aIsForInternalFieldPermissionLevel,
			BCnPermissionLevel aIsForDealerFieldPermissionLevel,
			BCnPermissionLevel aIsForCustomerFieldPermissionLevel,
			BCnPermissionLevel aFormattedTextFieldPermissionLevel,
			BCnPermissionLevel aIsImportantFieldPermissionLevel) {

		if (aSourceTocTextBlockEO != null) {
			BCcTocCategoryEO tocCategoryEO = aSourceTocTextBlockEO.getTocCategory();

			aTocTextBlockDetailOTO.setTocCategory(fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					tocCategoryEO.getTocCategoryId(),
					tocCategoryEO.getCategoryName()));
			aTocTextBlockDetailOTO.setKeyword(aSourceTocTextBlockEO.getKeyword());
			aTocTextBlockDetailOTO.setActive(aSourceTocTextBlockEO.isActive());
			aTocTextBlockDetailOTO.setForInternal(aSourceTocTextBlockEO.isForInternal());
			aTocTextBlockDetailOTO.setForDealer(aSourceTocTextBlockEO.isForDealer());
			aTocTextBlockDetailOTO.setForCustomer(aSourceTocTextBlockEO.isForCustomer());
			aTocTextBlockDetailOTO.setFormattedText(aSourceTocTextBlockEO.getFormattedText());
			aTocTextBlockDetailOTO.setImportant(aSourceTocTextBlockEO.isImportant());
		}
		else {
			aTocTextBlockDetailOTO.setTocCategory(null);
			aTocTextBlockDetailOTO.setKeyword(null);
			aTocTextBlockDetailOTO.setActive(false);
			aTocTextBlockDetailOTO.setForInternal(false);
			aTocTextBlockDetailOTO.setForDealer(false);
			aTocTextBlockDetailOTO.setForCustomer(false);
			aTocTextBlockDetailOTO.setFormattedText(null);
			aTocTextBlockDetailOTO.setImportant(false);
		}

		aTocTextBlockDetailOTO.setUsed(false);

		aTocTextBlockDetailOTO.setTocTextBlockId(null);
		aTocTextBlockDetailOTO.setTocTextBlockCode(null);

		aTocTextBlockDetailOTO.setCreatedByUserName(null);
		aTocTextBlockDetailOTO.setCreatedAt(null);
		aTocTextBlockDetailOTO.setChangedByUserName(null);
		aTocTextBlockDetailOTO.setChangedAt(null);

		aTocTextBlockDetailOTO.setChangeTimestamp(null);

		aTocTextBlockDetailOTO.setMaxTocTextBlockSize(aMaxTocTextSize);

		aTocTextBlockDetailOTO.setTocTextBlockCreationPermissionLevel(aTocTextBlockCreationPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockModificationPermissionLevel(aTocTextBlockModificationPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockCopyingPermissionLevel(aTocTextBlockCopyingPermissionLevel);
		aTocTextBlockDetailOTO.setTocTextBlockDeletionPermissionLevel(aTocTextBlockDeletionPermissionLevel);
		aTocTextBlockDetailOTO.setViewTocTextBlockPromoteActionListPermissionLevel(aViewTocTextBlockPromoteActionListPermissionLevel);

		aTocTextBlockDetailOTO.setTocCategoryFieldPermissionLevel(aTocCategoryFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForInternalFieldPermissionLevel(aIsForInternalFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForDealerFieldPermissionLevel(aIsForDealerFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsForCustomerFieldPermissionLevel(aIsForCustomerFieldPermissionLevel);
		aTocTextBlockDetailOTO.setFormattedTextFieldPermissionLevel(aFormattedTextFieldPermissionLevel);
		aTocTextBlockDetailOTO.setIsImportantFieldPermissionLevel(aIsImportantFieldPermissionLevel);

		return aTocTextBlockDetailOTO;
	}

	/**
	 * Fills {@link BCiTocTextBlockPromoteActionBrowseViewOTO}
	 *
	 * @param aTocTextBlockPromoteActionBrowseViewOTO TO to fill
	 * @param aTocTextBlockPromoteActionItemList toc text block promote action item list
	 * @param aTocTextBlockPromoteActionItemCount toc text block promote action item count
	 * @param aTocTextBlockPromoteActionExportListPermissionLevel toc text block promote action export list permission level
	 * @return filled TO
	 */
	public BCigdTocTextBlockPromoteActionBrowseViewOTO fillTocTextBlockPromoteActionBrowseViewOTO(
			BCigdTocTextBlockPromoteActionBrowseViewOTO aTocTextBlockPromoteActionBrowseViewOTO,
			List<BCiTocTextBlockPromoteActionItemOTO> aTocTextBlockPromoteActionItemList,
			Long aTocTextBlockPromoteActionItemCount,
			BCnPermissionLevel aTocTextBlockPromoteActionExportListPermissionLevel) {

		aTocTextBlockPromoteActionBrowseViewOTO.setData(aTocTextBlockPromoteActionItemList);
		aTocTextBlockPromoteActionBrowseViewOTO.setTotalCount(aTocTextBlockPromoteActionItemCount);
		aTocTextBlockPromoteActionBrowseViewOTO.setTocTextBlockPromoteActionExportListPermissionLevel(aTocTextBlockPromoteActionExportListPermissionLevel);

		return aTocTextBlockPromoteActionBrowseViewOTO;
	}
	
}
