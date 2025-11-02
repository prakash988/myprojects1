package com.bcpraha.prj.sdsc.bl.facade.community.member;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCigdMemberViewOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcMemberTOHelper}
 * </p>
 * <p>
 * Description: Member TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1502 $
 * @date 19.10.2016 10:02:50
 */
@Service
public class BCcMemberTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDefaultMemberImageResolver defaultMemberImageResolver;

	/**
	 * Fills {@link BCiMemberContextDataOTO}
	 *
	 * @param aMemberContextOTO The TO to fill
	 * @param aMemberEO the member EO
	 * @return the filled OTO
	 */
	public BCigdMemberContextDataOTO fillMemberContextDataOTO(BCigdMemberContextDataOTO aMemberContextOTO, BCcMemberEO aMemberEO) {

		aMemberContextOTO.setMemberId(aMemberEO.getMemberId());

		return aMemberContextOTO;
	}

	/**
	 * Fills {@link BCiMemberInfoOTO}
	 *
	 * @param aMemberInfoOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aMemberViewingPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdMemberInfoOTO fillMemberInfoOTO(
			BCigdMemberInfoOTO aMemberInfoOTO,
			BCcMemberEO aMemberEO,
			BCnPermissionLevel aMemberViewingPermissionLevel) {

		BCcUserEO userEO = aMemberEO.getUser();
		BCcImageEO imageEO = aMemberEO.getImage();

		BCcDataId imageId;
		if (imageEO == null) {
			imageId = defaultMemberImageResolver.resolveDefaultMemberImageId(aMemberEO);
		}
		else {
			imageId = imageEO.getImageId();
		}

		aMemberInfoOTO.setMemberId(aMemberEO.getMemberId());
		aMemberInfoOTO.setFirstName(userEO.getFirstName());
		aMemberInfoOTO.setLastName(userEO.getLastName());
		aMemberInfoOTO.setDisplayName(resolveDisplayName(userEO, BCnPermissionLevel.ENABLED.equals(aMemberViewingPermissionLevel)));
		aMemberInfoOTO.setMemberImageId(imageId);

		aMemberInfoOTO.setMemberViewingPermissionLevel(aMemberViewingPermissionLevel);

		return aMemberInfoOTO;
	}

	/**
	 * Fills {@link BCiMemberExtendedInfoOTO}
	 *
	 * @param aMemberExtendedInfoOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aArticleCount the number of articles posted by the member
	 * @param aMemberViewingPermissionLevel member viewing permission level
	 * @return Filled OTO
	 */
	public BCigdMemberExtendedInfoOTO fillMemberExtendedInfoOTO(
			BCigdMemberExtendedInfoOTO aMemberExtendedInfoOTO,
			BCcMemberEO aMemberEO,
			Integer aArticleCount, BCnPermissionLevel aMemberViewingPermissionLevel) {

		fillMemberInfoOTO(aMemberExtendedInfoOTO, aMemberEO, aMemberViewingPermissionLevel);

		aMemberExtendedInfoOTO.setSignature(aMemberEO.getSignature());
		aMemberExtendedInfoOTO.setArticleCount(aArticleCount);

		return aMemberExtendedInfoOTO;
	}

	/**
	 * Fills {@link BCiMemberItemOTO}
	 *
	 * @param aMemberItemOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aIsOnline Indicates whether the member is online or not
	 * @param aMemberViewingPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdMemberItemOTO fillMemberItemOTO(
			BCigdMemberItemOTO aMemberItemOTO,
			BCcMemberEO aMemberEO,
			boolean aIsOnline,
			BCnPermissionLevel aMemberViewingPermissionLevel) {

		fillMemberInfoOTO(aMemberItemOTO, aMemberEO, aMemberViewingPermissionLevel);

		aMemberItemOTO.setOnline(aIsOnline);

		aMemberItemOTO.setMemberContact(false);
		aMemberItemOTO.setMemberContactId(null);
		aMemberItemOTO.setMemberContactState(null);
		aMemberItemOTO.setMemberContactChangeTimestamp(null);
		aMemberItemOTO.setHobbyDescription(aMemberEO.getHobbyDescription());
		aMemberItemOTO.setSignature(aMemberEO.getSignature());

		return aMemberItemOTO;
	}

	/**
	 * Fills {@link BCiMemberItemOTO}
	 *
	 * @param aMemberItemOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aHobbyDescription hobby description
	 * @param aSignature signature
	 * @param aIsOnline Indicates whether the member is online or not
	 * @param aMemberViewingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberItemOTO fillMemberItemOTO(
			BCigdMemberItemOTO aMemberItemOTO,
			BCcMemberEO aMemberEO,
			String aHobbyDescription,
			String aSignature,
			boolean aIsOnline,
			BCnPermissionLevel aMemberViewingPermissionLevel) {

		fillMemberInfoOTO(aMemberItemOTO, aMemberEO, aMemberViewingPermissionLevel);

		aMemberItemOTO.setOnline(aIsOnline);

		aMemberItemOTO.setMemberContact(false);
		aMemberItemOTO.setMemberContactId(null);
		aMemberItemOTO.setMemberContactState(null);
		aMemberItemOTO.setMemberContactChangeTimestamp(null);
		aMemberItemOTO.setHobbyDescription(StringUtils.isEmpty(aHobbyDescription) ? aMemberEO.getHobbyDescription() : aHobbyDescription);
		aMemberItemOTO.setSignature(StringUtils.isEmpty(aSignature) ? aMemberEO.getSignature() : aSignature);

		return aMemberItemOTO;
	}

	/**
	 * Fills {@link BCiMemberItemOTO}
	 *
	 * @param aMemberItemOTO OTO to fill
	 * @param aMemberContactEO the member EO
	 * @param aIsOnline Indicates whether the member is online or not
	 * @param aMemberViewingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberItemOTO fillMemberItemOTO(
			BCigdMemberItemOTO aMemberItemOTO,
			BCcMemberContactEO aMemberContactEO,
			boolean aIsOnline,
			BCnPermissionLevel aMemberViewingPermissionLevel) {

		BCcMemberEO memberEO = aMemberContactEO.getContact();

		fillMemberInfoOTO(aMemberItemOTO, memberEO, aMemberViewingPermissionLevel);

		aMemberItemOTO.setOnline(aIsOnline);

		aMemberItemOTO.setMemberContact(true);
		aMemberItemOTO.setMemberContactId(aMemberContactEO.getMemberContactId());
		aMemberItemOTO.setMemberContactState(aMemberContactEO.getContactState());
		aMemberItemOTO.setMemberContactChangeTimestamp(aMemberContactEO.getChangeTimestamp());
		aMemberItemOTO.setHobbyDescription(memberEO.getHobbyDescription());
		aMemberItemOTO.setSignature(memberEO.getSignature());

		return aMemberItemOTO;
	}

	/**
	 * Fills {@link BCiMemberBrowseViewOTO}
	 *
	 * @param aMemberBrowseViewOTO OTO to fill
	 * @param aMemberList the list of member items
	 * @param aMemberCount the number of members
	 * @param aLoggedInMemberCount the number of "logged in" members
	 * @param aMemberCountViewingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberBrowseViewOTO fillMemberBrowseViewOTO(
			BCigdMemberBrowseViewOTO aMemberBrowseViewOTO,
			List<BCiMemberItemOTO> aMemberList,
			Long aMemberCount,
			Long aLoggedInMemberCount,
			BCnPermissionLevel aMemberCountViewingPermissionLevel) {

		aMemberBrowseViewOTO.setData(aMemberList);
		aMemberBrowseViewOTO.setTotalCount(aMemberCount);

		aMemberBrowseViewOTO.setLoggedInMemberCount(aLoggedInMemberCount);

		aMemberBrowseViewOTO.setMemberCountViewingPermissionLevel(aMemberCountViewingPermissionLevel);

		return aMemberBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiMemberListViewOTO}
	 *
	 * @param aMemberListViewOTO OTO to fill
	 * @param aViewMemberSearchPermissionLevel the permission level
	 * @param aViewMemberListPermissionLevel the permission level
	 * @param aViewMemberActivityListPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberListViewOTO fillMemberListViewOTO(
			BCigdMemberListViewOTO aMemberListViewOTO,
			BCnPermissionLevel aViewMemberSearchPermissionLevel,
			BCnPermissionLevel aViewMemberListPermissionLevel,
			BCnPermissionLevel aViewMemberActivityListPermissionLevel) {

		aMemberListViewOTO.setViewMemberSearchPermissionLevel(aViewMemberSearchPermissionLevel);
		aMemberListViewOTO.setViewMemberListPermissionLevel(aViewMemberListPermissionLevel);
		aMemberListViewOTO.setViewMemberActivityListPermissionLevel(aViewMemberActivityListPermissionLevel);

		return aMemberListViewOTO;
	}

	/**
	 * Fills {@link BCiMemberViewOTO}
	 *
	 * @param aMemberViewOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aViewMemberContactListPermissionLevel the permission level
	 * @param aViewMemberDetailPermissionLevel the permission level
	 * @param aViewMemberActivityListPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberViewOTO fillMemberViewOTO(
			BCigdMemberViewOTO aMemberViewOTO,
			BCcMemberEO aMemberEO,
			BCnPermissionLevel aViewMemberContactListPermissionLevel,
			BCnPermissionLevel aViewMemberDetailPermissionLevel,
			BCnPermissionLevel aViewMemberActivityListPermissionLevel) {

		aMemberViewOTO.setMemberId(aMemberEO.getMemberId());

		aMemberViewOTO.setViewMemberContactListPermissionLevel(aViewMemberContactListPermissionLevel);
		aMemberViewOTO.setViewMemberDetailPermissionLevel(aViewMemberDetailPermissionLevel);
		aMemberViewOTO.setViewMemberActivityListPermissionLevel(aViewMemberActivityListPermissionLevel);

		return aMemberViewOTO;
	}

	/**
	 * Fills {@link BCiMemberDetailOTO}
	 *
	 * @param aMemberDetailOTO OTO to fill
	 * @param aMemberEO the member EO
	 * @param aDealerEO the dealer EO
	 * @param aViewSignaturePermissionLevel the permission level
	 * @param aViewEmailNotificationTypePermissionLevel the permission level
	 * @param aMemberImageModificationPermissionLevel the permission level
	 * @param aMemberHobbyDescriptionModificationPermissionLevel the permission level
	 * @param aMemberSignatureModificationPermissionLevel the permission level
	 * @param aMemberEmailNotificationTypeModificationPermissionLevel the permission level
	 * @param aMemberEmailSendingPermissionLevel the permission level
	 * @param aMemberContactRequestSendingPermissionLevel the permission level
	 * @param aMemberContactDeletionPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMemberDetailOTO fillMemberDetailOTO(
			BCigdMemberDetailOTO aMemberDetailOTO,
			BCcMemberEO aMemberEO,
			BCcDealerEO aDealerEO,
			BCnPermissionLevel aViewSignaturePermissionLevel,
			BCnPermissionLevel aViewEmailNotificationTypePermissionLevel,
			BCnPermissionLevel aMemberImageModificationPermissionLevel,
			BCnPermissionLevel aMemberHobbyDescriptionModificationPermissionLevel,
			BCnPermissionLevel aMemberSignatureModificationPermissionLevel,
			BCnPermissionLevel aMemberEmailNotificationTypeModificationPermissionLevel,
			BCnPermissionLevel aMemberEmailSendingPermissionLevel,
			BCnPermissionLevel aMemberContactRequestSendingPermissionLevel,
			BCnPermissionLevel aMemberContactDeletionPermissionLevel) {

		fillMemberInfoOTO(aMemberDetailOTO, aMemberEO, BCnPermissionLevel.ENABLED);

		BCcUserEO userEO = aMemberEO.getUser();

		String dealerZipAndCity = null;
		if (aDealerEO != null) {
			dealerZipAndCity = BCsCommonUtils.resolveZipAndCity(aDealerEO.getZip(), aDealerEO.getCity());
		}

		aMemberDetailOTO.setDealerName(aDealerEO == null ? null : aDealerEO.getDealerName());
		aMemberDetailOTO.setDealerStreet(aDealerEO == null ? null : aDealerEO.getStreet());
		aMemberDetailOTO.setDealerZipAndCity(dealerZipAndCity);

		aMemberDetailOTO.setEmail(userEO.getSalesCompetitionEmail());
		aMemberDetailOTO.setHobbyDescription(aMemberEO.getHobbyDescription());
		aMemberDetailOTO.setSignature(aMemberEO.getSignature());
		aMemberDetailOTO.setEmailNotificationType(aMemberEO.getEmailNotificationType());

		aMemberDetailOTO.setChangeTimestamp(aMemberEO.getChangeTimestamp());

		aMemberDetailOTO.setViewSignaturePermissionLevel(aViewSignaturePermissionLevel);
		aMemberDetailOTO.setViewEmailNotificationTypePermissionLevel(aViewEmailNotificationTypePermissionLevel);

		aMemberDetailOTO.setMemberImageModificationPermissionLevel(aMemberImageModificationPermissionLevel);
		aMemberDetailOTO.setMemberHobbyDescriptionModificationPermissionLevel(aMemberHobbyDescriptionModificationPermissionLevel);
		aMemberDetailOTO.setMemberSignatureModificationPermissionLevel(aMemberSignatureModificationPermissionLevel);
		aMemberDetailOTO.setMemberEmailNotificationTypeModificationPermissionLevel(aMemberEmailNotificationTypeModificationPermissionLevel);

		aMemberDetailOTO.setMemberEmailSendingPermissionLevel(aMemberEmailSendingPermissionLevel);
		aMemberDetailOTO.setMemberContactRequestSendingPermissionLevel(aMemberContactRequestSendingPermissionLevel);
		aMemberDetailOTO.setMemberContactDeletionPermissionLevel(aMemberContactDeletionPermissionLevel);

		return aMemberDetailOTO;
	}

}
