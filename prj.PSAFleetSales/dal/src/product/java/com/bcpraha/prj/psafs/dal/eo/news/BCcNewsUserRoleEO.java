package com.bcpraha.prj.psafs.dal.eo.news;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcNewsUserRoleEO}</p>
 * <p>Description: News user role EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:05:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcNewsUserRoleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId newsUserRoleId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.NEWS_ID_NULLABLE)
	private BCcNewsEO news;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;
	
	
	/**
	 * Constructs {@link BCcNewsUserRoleEO}
	 */
	public BCcNewsUserRoleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getNewsUserRoleId();
	}

	
	/**
	 * @return the newsUserRoleId
	 */
	public BCcDataId getNewsUserRoleId() {
		return newsUserRoleId;
	}
	
	
	/**
	 * @return the news
	 */
	public BCcNewsEO getNews() {
		return news;
	}
	
	/**
	 * @param aNews the news to set
	 */
	public void setNews(BCcNewsEO aNews) {
		news = aNews;
	}

	
	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}
	
	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	
	
}
