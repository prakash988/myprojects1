package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiBenefitAssignmentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBenefitEO}
 * </p>
 * <p>
 * Description: Protocol benefit EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 23.5.2021 15:43:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBenefitEO extends BCcCommonPersistentEO implements BCiBenefitAssignmentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_BENEFIT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_BENEFIT_ID_NULLABLE, unique = true)
	private BCcDataId protocolBenefitId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	private BCcBenefitEO benefit;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	private String benefitName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BENEFIT_HISTORY_EO.PROTOCOL_BENEFIT, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_BENEFIT_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolBenefitHistoryEO> protocolBenefitHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolBenefitEO}
	 */
	public BCcProtocolBenefitEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBenefitId();
	}

	/**
	 * @return the protocolBenefitId
	 */
	public BCcDataId getProtocolBenefitId() {
		return protocolBenefitId;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the benefit
	 */
	public BCcBenefitEO getBenefit() {
		return benefit;
	}

	/**
	 * @param aBenefit the benefit
	 */
	public void setBenefit(BCcBenefitEO aBenefit) {
		benefit = aBenefit;
	}

	/**
	 * @return the benefitName
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * @param aBenefitName the benefitName
	 */
	public void setBenefitName(String aBenefitName) {
		benefitName = aBenefitName;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * @return the protocol benefit history collection
	 */
	public Collection<BCcProtocolBenefitHistoryEO> getProtocolBenefitHistoryCollection() {
		return protocolBenefitHistoryCollection;
	}
}
