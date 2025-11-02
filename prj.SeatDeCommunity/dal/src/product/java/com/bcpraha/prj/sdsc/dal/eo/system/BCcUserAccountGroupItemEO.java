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
 * Title: {@link BCcUserAccountGroupItemEO}
 * </p>
 * <p>
 * Description: Account group item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 13:49
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcUserAccountGroupItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId userAccountGroupItemId;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ACCOUNT_GROUP_ID_NULLABLE)
	private BCcUserAccountGroupEO userAccountGroup;

	@Nullable(BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	/**
	 * Constructs {@link BCcUserAccountGroupItemEO}
	 */
	public BCcUserAccountGroupItemEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserAccountGroupItemId();
	}

	/**
	 * @return the userAccountGroupItemId
	 */
	public BCcDataId getUserAccountGroupItemId() {
		return userAccountGroupItemId;
	}

	/**
	 * @return the userAccountGroup
	 */
	public BCcUserAccountGroupEO getUserAccountGroup() {
		return userAccountGroup;
	}

	/**
	 * @param aUserAccountGroup the userAccountGroup
	 */
	public void setUserAccountGroup(BCcUserAccountGroupEO aUserAccountGroup) {
		userAccountGroup = aUserAccountGroup;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}
}
