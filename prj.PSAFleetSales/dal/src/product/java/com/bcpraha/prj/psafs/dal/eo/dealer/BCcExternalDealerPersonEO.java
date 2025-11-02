package com.bcpraha.prj.psafs.dal.eo.dealer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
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
 * @date 1.2.2013 19:29:58
 * @version $Rev: 158 $
 */

@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalDealerPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId externalDealerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO dealerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_IDENT_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_DEALER_PERSON_ENTITY.EXTERNAL_DEALER_PERSON_IDENT_LENGTH)
	private String externalDealerPersonIdent;
	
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
	 * @return the externalDealerPersonIdent
	 */
	public String getExternalDealerPersonIdent() {
		return externalDealerPersonIdent;
	}

	/**
	 * @param aExternalDealerPersonIdent the externalDealerPersonIdent to set
	 */
	public void setExternalDealerPersonIdent(String aExternalDealerPersonIdent) {
		externalDealerPersonIdent = aExternalDealerPersonIdent;
	}


}
