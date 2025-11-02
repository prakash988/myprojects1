package com.bcpraha.prj.psafs.dal.eo.news;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcNewsForGridEO}</p>
 * <p>Description: News for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:08:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcNewsForGridEO extends BCcCommonEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_NEWS_ENTITY.NEWS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.NEWS_ID_FIELD_NAME, unique = true)
	private BCcDataId newsId;

	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.TITLE_FIELD_NAME, insertable = false, updatable = false)
	private String title;

	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;
	
	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.IS_DOCUMENT_ATTACHED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDocumentAttached;

	@Column(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.DOCUMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String documentName;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.CREATED_BY_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcUserEO createUser;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgMetadata.V_NEWS_FOR_GRID_ENTITY.CHANGED_BY_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	@NotFound(action = NotFoundAction.IGNORE)
	private BCcUserEO changeUser;	
	
	/**
	 * Constructs {@link BCcNewsForGridEO}
	 */
	public BCcNewsForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getNewsId();
	}
	
	/**
	 * @return the newsId
	 */
	public BCcDataId getNewsId() {
		return newsId;
	}

	
	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	
	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	
	/**
	 * @return the isActive
	 */
	public boolean isActive() {
		return isActive;
	}

	
	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	
	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	
	/**
	 * @return the isDocumentAttached
	 */
	public boolean isDocumentAttached() {
		return isDocumentAttached;
	}

	
	/**
	 * @return the documentName
	 */
	public String getDocumentName() {
		return documentName;
	}

	/**
	 * @return the createUser
	 */
	public BCcUserEO getCreateUser() {
		return createUser;
	}

	/**
	 * @return the changeUser
	 */
	public BCcUserEO getChangeUser() {
		return changeUser;
	}
	
}
