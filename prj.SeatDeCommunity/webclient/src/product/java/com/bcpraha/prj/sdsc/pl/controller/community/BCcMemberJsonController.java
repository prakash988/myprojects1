package com.bcpraha.prj.sdsc.pl.controller.community;

import java.io.IOException;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiMemberFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCnMemberListType;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcMemberJsonController}
 * </p>
 * <p>
 * Description: Member JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 22.11.2016 17:03
 */
@Controller
@RequestMapping("/member")
public class BCcMemberJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiMemberFacade memberFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the member list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readMemberListView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberListView(ModelMap aModelMap) {

		BCiMemberListViewOTO memberListView = memberFacade.getMemberListView();
		getJsonSerializer().fillConvertedBasicData(aModelMap, memberListView);
	}

	/**
	 * Reads the member browse view
	 *
	 * @param aModelMap model map
	 * @param aMemberId topic ID
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readMemberBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "memberId", required = false) BCcDataId aMemberId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCnMemberListType memberListType = aMemberId != null ? BCnMemberListType.ALL_CONTACTS : BCnMemberListType.ALL;

		BCiMemberBrowseViewOTO memberBrowseView = memberFacade.getMemberBrowseView(memberListType, aMemberId, aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, memberBrowseView);
	}

	/**
	 * Reads the member browse view
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aMemberListType the member list type
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readMemberBrowseModernView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberBrowseModernView(
			ModelMap aModelMap,
			@RequestParam(value = "memberId", required = false) BCcDataId aMemberId,
			@RequestParam(value = "memberListType", required = false) BCnMemberListType aMemberListType,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCnMemberListType memberListType = aMemberListType;

		if (aMemberListType == null) {
			memberListType = aMemberId != null ? BCnMemberListType.ACCEPTED_CONTACTS : BCnMemberListType.ALL;
		}

		BCiMemberBrowseViewOTO memberBrowseView = memberFacade.getMemberBrowseView(memberListType, aMemberId, aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, memberBrowseView);
	}

	/**
	 * Reads the logged-in member browse view
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readLoggedInMemberBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readLoggedInMemberBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiMemberBrowseViewOTO memberBrowseView = memberFacade.getLoggedInMemberBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, memberBrowseView);
	}

	/**
	 * Reads the new member browse view
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readNewMemberBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readNewMemberBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiMemberBrowseViewOTO memberBrowseView = memberFacade.getNewMemberBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, memberBrowseView);
	}

	/**
	 * Reads the member view
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 */
	@RequestMapping(value = "/readMemberView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberView(ModelMap aModelMap, @RequestParam(value = "memberId", required = false) BCcDataId aMemberId) {

		BCiMemberViewOTO memberView = memberFacade.getMemberView(aMemberId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, memberView);
	}

	/**
	 * Reads the member detail
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 */
	@RequestMapping(value = "/readMemberDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberDetail(ModelMap aModelMap, @RequestParam(value = "memberId") BCcDataId aMemberId) {

		BCiMemberDetailOTO memberDetail = memberFacade.getMemberDetail(aMemberId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, memberDetail);
	}

	/**
	 * Modifies the member image
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aImage image
	 * @param aImageCropDataITO image crop data
	 * @param aChangeTimestamp change timestamp
	 * @throws IOException e
	 */
	@RequestMapping(value = "/updateMemberImage" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateMemberImage(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "image") MultipartFile aImage,
			@RequestParam(value = "imageCropData", required = false) BCiImageCropDataITO aImageCropDataITO,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) throws IOException {

		String originalFilename = aImage.getOriginalFilename();
		if (originalFilename == null) {
			throw new IllegalArgumentException("The original file name is null!");
		}

		BCigdDocumentITO newImageITO = new BCcgdDocumentITO();

		newImageITO.setDocumentData(aImage.getBytes());
		newImageITO.setCreateDate(Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, LocaleContextHolder.getLocale()).getTime());
		newImageITO.setDocumentExtension(BCsFileUtils.getFileExtension(originalFilename));
		newImageITO.setDocumentName(BCsFileUtils.getFileName(originalFilename));
		newImageITO.setTemporary(false);

		memberFacade.modifyMemberImage(aMemberId, newImageITO, aImageCropDataITO, aChangeTimestamp);
	}

	/**
	 * Modifies the member hobby description
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aHobbyDescription hobby description
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/updateMemberHobbies" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateMemberHobbies(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "hobbyDescription", required = false) String aHobbyDescription,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.modifyMemberHobbyDescription(aMemberId, aHobbyDescription, aChangeTimestamp);
	}

	/**
	 * Modifies the member signature
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aSignature signature
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/updateMemberSignature" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateMemberSignature(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "signature", required = false) String aSignature,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.modifyMemberSignature(aMemberId, aSignature, aChangeTimestamp);
	}

	/**
	 * Modifies the member email notification type
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aEmailNotificationType email notification type
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/updateMemberEmailNotificationType" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateMemberEmailNotificationType(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "emailNotificationType") BCnEmailNotificationType aEmailNotificationType,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.modifyMemberEmailNotification(aMemberId, aEmailNotificationType, aChangeTimestamp);
	}

	/**
	 * Sends a member contact request
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/sendMemberContactRequest" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void sendMemberContactRequest(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.sendMemberContactRequest(aMemberId, aChangeTimestamp);
	}

	/**
	 * Accepts a member contact request
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/acceptMemberContactRequest" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void acceptMemberContactRequest(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.acceptMemberContactRequest(aMemberId, aChangeTimestamp);
	}

	/**
	 * Refuse a member contact request
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/refuseMemberContactRequest" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void refuseMemberContactRequest(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.refuseMemberContactRequest(aMemberId, aChangeTimestamp);
	}

	/**
	 * Delete a member contact
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteMemberContact" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteMemberContact(
			ModelMap aModelMap,
			@RequestParam(value = "memberId") BCcDataId aMemberId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		memberFacade.deleteMemberContact(aMemberId, aChangeTimestamp);
	}

	/**
	 * Reads the member browse view
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readMemberSearchResultBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberSearchResultBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiMemberSearchResultBrowseViewOTO memberSearchResultBrowseViewOTO = memberFacade.getMemberSearchResultBrowseView(
				aSearchPattern,
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, memberSearchResultBrowseViewOTO);
	}

	/**
	 * Reads the member browse view
	 *
	 * @param aModelMap model map
	 * @param aSearchQuery search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readMemberSearchResultModernView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberSearchResultModernView(
			ModelMap aModelMap,
			@RequestParam(value = "searchQuery", required = false) String aSearchQuery,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiMemberSearchResultBrowseViewOTO memberSearchResultBrowseViewOTO = memberFacade.getMemberSearchResultBrowseView(
				aSearchQuery,
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, memberSearchResultBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the member list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readMemberListViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.MEMBER_LIST);

		memberFacade.modifyMemberListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the view configuration for the member detail view
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 */
	@RequestMapping(value = "/readMemberViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMemberViewConfiguration(
			ModelMap aModelMap, @RequestParam(value = "memberId", required = false) BCcDataId aMemberId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.MEMBER);

		memberFacade.modifyMemberViewConfiguration(aMemberId, viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

}
