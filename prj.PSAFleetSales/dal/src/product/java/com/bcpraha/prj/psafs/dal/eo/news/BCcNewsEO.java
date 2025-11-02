package com.bcpraha.prj.psafs.dal.eo.news;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcNewsEO}</p>
 * <p>Description: News EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DSY_NEWS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_NEWS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_NEWS_ENTITY.SEQUENCE_NAME)
})
public class BCcNewsEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_NEWS_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_NEWS_ENTITY.NEWS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.NEWS_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.NEWS_ID_NULLABLE, unique = true)
	private BCcDataId newsId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_NEWS_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_NEWS_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSY_NEWS_ENTITY.TITLE_LENGTH)
	private String title;

	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.DESCRIPTION_NULLABLE)
	private String description;
	
	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_NEWS_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_NEWS_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;
	
	@OneToMany(mappedBy = BCcgEntityMetadata.NEWS_DOCUMENT_EO.NEWS, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	private final Collection<BCcNewsDocumentEO> newsDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.NEWS_USER_ROLE_EO.NEWS, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	private final Collection<BCcNewsUserRoleEO> newsUserRoleCollection = new ArrayList<>();
	
	/**
	 * Constructs {@link BCcNewsEO}
	 */
	public BCcNewsEO() {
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

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}	
	
	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}
	
	/**
	 * @param aTitle the title to set
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	
	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	
	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}
	
	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	
	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}
	
	/**
	 * @param aValidSince the validSince to set
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	
	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}
	
	/**
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	
	/**
	 * @return the newsDocumentCollection
	 */
	public Collection<BCcNewsDocumentEO> getNewsDocumentCollection() {
		return newsDocumentCollection;
	}

	
	/**
	 * @return the newsUserRoleCollection
	 */
	public Collection<BCcNewsUserRoleEO> getNewsUserRoleCollection() {
		return newsUserRoleCollection;
	}
	
}
