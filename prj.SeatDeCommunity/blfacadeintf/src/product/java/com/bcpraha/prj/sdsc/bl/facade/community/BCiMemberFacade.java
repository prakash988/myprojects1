package com.bcpraha.prj.sdsc.bl.facade.community;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCnMemberListType;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;

/**
 * <p>
 * Title: {@link BCiMemberFacade}
 * </p>
 * <p>
 * Description: Member facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1464 $
 * @date 20.10.2016 22:04:50
 */
@Validated
public interface BCiMemberFacade {

	/**
	 * Gets the data for the member list view
	 *
	 * @return the data for the member list view
	 */
	@Deprecated // Extjs classic only
	@NotNull
	@Valid
	@ValidTO
	BCiMemberListViewOTO getMemberListView();

	/**
	 * Modifies the member list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyMemberListViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets the list of members. If the member identifier is passed then the contacts of the given
	 * member is returned
	 *
	 * @param aMemberListType the member list type
	 * @param aMemberId the identifier of the member (optional)
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of the member items
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMemberBrowseViewOTO getMemberBrowseView(
			@NotNull BCnMemberListType aMemberListType,
			BCcDataId aMemberId,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the list of the "logged-in" members.
	 *
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of the member items
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMemberBrowseViewOTO getLoggedInMemberBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the list of the "new" members.
	 *
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of the member items
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMemberBrowseViewOTO getNewMemberBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the member view
	 *
	 * @param aMemberId the identifier of the member (<code>null</code> represents the current member)
	 * @return the member view
	 */
	@Deprecated // Extjs classic only
	@NotNull
	@Valid
	@ValidTO
	BCiMemberViewOTO getMemberView(BCcDataId aMemberId);

	/**
	 * Modifies the member view configuration
	 *
	 * @param aMemberId the identifier of the member (<code>null</code> represents the current member)
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	/* HPTASK simon.kohout 13.03.2019 11:55 create test  */
	BCiViewConfigurationOTO modifyMemberViewConfiguration(
			BCcDataId aMemberId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets the member detail data
	 *
	 * @param aMemberId the identifier of the member
	 * @return the member detail data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMemberDetailOTO getMemberDetail(@NotNull BCcDataId aMemberId);

	/**
	 * Modifies the member image
	 *
	 * @param aMemberId the identifier of the member
	 * @param aImageITO new image
	 * @param aImageCropDataITO image crop data
	 * @param aChangeTimestamp the change time stamp
	 */
	void modifyMemberImage(
			@NotNull BCcDataId aMemberId,
			@NotNull @Valid @ValidTO BCiDocumentITO aImageITO,
			@Valid @ValidTO BCiImageCropDataITO aImageCropDataITO,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies the member hobby description
	 *
	 * @param aMemberId the identifier of the member
	 * @param aHobbyDescription the new hobby description
	 * @param aChangeTimestamp the change time stamp
	 */
	void modifyMemberHobbyDescription(
			@NotNull BCcDataId aMemberId,
			@Size(max = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_LENGTH) String aHobbyDescription,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies the member signature
	 *
	 * @param aMemberId the identifier of the member
	 * @param aSignature the signature
	 * @param aChangeTimestamp the change time stamp
	 */
	void modifyMemberSignature(
			@NotNull BCcDataId aMemberId,
			@Size(max = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.SIGNATURE_LENGTH) String aSignature,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies the member's email notification type
	 *
	 * @param aMemberId the identifier of the member
	 * @param aEmailNotificationType the email notification type
	 * @param aChangeTimestamp the change time stamp
	 */
	void modifyMemberEmailNotification(
			@NotNull BCcDataId aMemberId,
			@NotNull BCnEmailNotificationType aEmailNotificationType,
			@NotNull Long aChangeTimestamp);

	/**
	 * Sends the contact request
	 *
	 * @param aMemberId the identifier of the member
	 * @param aChangeTimestamp the change time stamp
	 */
	void sendMemberContactRequest(
			@NotNull BCcDataId aMemberId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Accepts the contact request
	 *
	 * @param aMemberContactId the identifier of the member contact
	 * @param aChangeTimestamp the change time stamp
	 */
	void acceptMemberContactRequest(
			@NotNull BCcDataId aMemberContactId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Refuses the contact request
	 *
	 * @param aMemberContactId the identifier of the member contact
	 * @param aChangeTimestamp the change time stamp
	 */
	void refuseMemberContactRequest(
			@NotNull BCcDataId aMemberContactId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Deletes the contact request
	 *
	 * @param aMemberId the identifier of the member
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteMemberContact(
			@NotNull BCcDataId aMemberId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Gets the list of founded members.
	 *
	 * @param aSearchPattern the search patter (first name, last name)
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of founded members.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMemberSearchResultBrowseViewOTO getMemberSearchResultBrowseView(String aSearchPattern, Integer aStartIndex, Integer aRecordCount);

}
