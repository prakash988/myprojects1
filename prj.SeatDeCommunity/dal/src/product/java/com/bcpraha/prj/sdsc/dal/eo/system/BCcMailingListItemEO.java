package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMailingListItemEO}
 * </p>
 * <p>
 * Description: Mailing list item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/20/2019 3:19 PM
 */

@Entity
@Table(name = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcMailingListItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId mailingListItemId;

	@Nullable(BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ID_NULLABLE)
	private BCcMailingListEO mailingList;

	@Nullable(BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_LENGTH)
	private String email;

	/**
	 * @return the mailingListItemId
	 */
	public BCcDataId getMailingListItemId() {
		return mailingListItemId;
	}

	/**
	 * @param aMailingListItemId the mailingListItemId
	 */
	public void setMailingListItemId(BCcDataId aMailingListItemId) {
		mailingListItemId = aMailingListItemId;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the mailingList
	 */
	public BCcMailingListEO getMailingList() {
		return mailingList;
	}

	/**
	 * @param aMailingList the mailingList
	 */
	public void setMailingList(BCcMailingListEO aMailingList) {
		mailingList = aMailingList;
	}

	@Override
	protected Object getBusinessKey() {
		return getMailingListItemId();
	}
}
