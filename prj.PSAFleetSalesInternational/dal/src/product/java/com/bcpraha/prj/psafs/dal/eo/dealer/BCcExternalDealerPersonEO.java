package com.bcpraha.prj.psafs.dal.eo.dealer;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemImportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDealerPersonEO}
 * </p>
 * <p>
 * Description: External dealer person EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 158 $
 * @date 1.2.2013 19:29:58
 */
@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalDealerPersonEO extends BCcCommonPersistentEO
		implements BCiExternalSystemImportableDataEO<BCcExternalDealerPersonLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId externalDealerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO dealerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;
	
	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE)
	private BCcExternalDealerPersonLogEO lastExternalImportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_LOG_EO.EXTERNAL_DEALER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalDealerPersonLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcExternalDealerPersonEO}
	 */
	public BCcExternalDealerPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalDealerPersonId();
	}

	/**
	 * @return the externalDealerPersonId
	 */
	public BCcDataId getExternalDealerPersonId() {
		return externalDealerPersonId;
	}

	/**
	 * @return the dealerPerson
	 */
	public BCcDealerPersonEO getDealerPerson() {
		return dealerPerson;
	}

	/**
	 * @param aDealerPerson the dealerPerson to set
	 */
	public void setDealerPerson(BCcDealerPersonEO aDealerPerson) {
		dealerPerson = aDealerPerson;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the externalDealerPersonIdent
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * @param aExternalDealerPersonIdent the externalDealerPersonIdent to set
	 */
	public void setExternalDataIdent(String aExternalDealerPersonIdent) {
		externalDataIdent = aExternalDealerPersonIdent;
	}

	/**
	 * @return the externalDataChangedAt
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * @param aExternalDataChangedAt the externalDataChangedAt
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	/**
	 * @return the lastExternalImportLog
	 */
	public BCcExternalDealerPersonLogEO getLastExternalImportLog() {
		return lastExternalImportLog;
	}

	/**
	 * @param aLastExternalImportLog the lastExternalImportLog
	 */
	public void setLastExternalImportLog(BCcExternalDealerPersonLogEO aLastExternalImportLog) {
		lastExternalImportLog = aLastExternalImportLog;
	}

	/**
	 * @return the externalLogCollection
	 */
	public Collection<BCcExternalDealerPersonLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
