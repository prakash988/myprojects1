package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import javax.validation.ConstraintViolationException;

import org.springframework.security.access.AccessDeniedException;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;

/**
 * <p>
 * Title: {@link BCsCustomerContractWorkflowStepFactory}
 * </p>
 * <p>
 * Description: Customer contract workflow step factory
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 23. 1. 2014 10:59:13
 * @version $Rev$
 */
public final class BCsCustomerContractWorkflowStepFactory {

	private BCsCustomerContractWorkflowStepFactory() {}

	/**
	 * @param aPeugeotWorkflowState state to get step for
	 * @return appropriate step
	 */
	public static BCiWorkflowStep getWorkflowStepFor(BCnPeugeotWorkflowState aPeugeotWorkflowState) {

		switch (aPeugeotWorkflowState) {
		case START:
			return new BCcWorkflowStep<>(new BCcWorkflowStepCommand<Void, Void>() {
				@Override
				public Void execute(Void aParam) {
					return aParam;
				}
			});

		case DEALER_START_LOGIN:
		case DEALER_LOGIN:
		case DEALER_LOGIN1:
			return loginStepFor(BCsTestUserHelper.WOLF_PEUGEOT);

		case KAM_START_LOGIN:
		case KAM_LOGIN:
		case KAM_LOGIN1:
			return loginStepFor(BCsTestUserHelper.TASSNER_PEUGEOT);

		case BACK_OFFICE_START_LOGIN:
		case BACK_OFFICE_LOGIN:
		case BACK_OFFICE_LOGIN1:
			return loginStepFor(BCsTestUserHelper.ASSMANN_PEUGEOT);

		case DEALER_CREATE_APPLIED_DEALER:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(7L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

		case DEALER_CREATE_APPLIED_KAM:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(5L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.KEY_ACCOUNT_MANAGER));

		case DEALER_INVALID_MODIFY:
			return new BCcWorkflowStep<>(
					new BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.DEALER),
					AccessDeniedException.class);

		case KAM_CREATE_RECOMMENDED:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(5L),
					BCnCustomerContractState.RECOMMENDED,
					BCnUserRole.BACK_OFFICE));

		case KAM_INVALID_MODIFY:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.EXPIRED,
					BCnUserRole.DEALER), AccessDeniedException.class);

		case BACK_OFFICE_CREATE_RELEASED:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(1L),
					BCnCustomerContractState.RELEASED,
					null));

		case BACK_OFFICE_CREATE_SENT_TO_KAM:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(1L),
					BCnCustomerContractState.SENT_TO_KAM,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_CREATE_BACK_OFFICE_PROCESSING:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(1L),
					BCnCustomerContractState.BACK_OFFICE_PROCESSING,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_CREATE_SENT_TO_CUSTOMER:
			return new BCcWorkflowStep<>(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(1L),
					BCnCustomerContractState.SENT_TO_CUSTOMER,
					BCnUserRole.BACK_OFFICE));

		case DEALER_MODIFY_FIELDS:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					// aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() +
					// "+");
				}
			});

		case BACK_OFFICE_MODIFY_STATE:
		case BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE:
		case KAM_MODIFY_STATE:
		case LOGIN1:
			return getDummyStep();

		case KAM_MODIFY_STATE_TO_RECOMMENDED:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.RECOMMENDED,
					BCnUserRole.BACK_OFFICE));

		case KAM_MODIFY_FIELDS:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setAdvertisingSubsidy(false);
					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					// aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() +
					// "+");
				}
			});

		case KAM_INVALID_MODIFY1:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setValidSince(null);
				}
			}, ConstraintViolationException.class);

		case DEALER_MODIFY_RESPONSIBLE_ROLE_TO_KAM:
		case BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_KAM:
			return new BCcWorkflowStep<>(new BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.KEY_ACCOUNT_MANAGER));

		case BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_BACK_OFFICE:
			return new BCcWorkflowStep<>(new BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_CUSTOMER:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.SENT_TO_CUSTOMER,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_BACK_OFFICE_PROCESSING:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.BACK_OFFICE_PROCESSING,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_KAM:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.SENT_TO_KAM,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_REFUSED:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.REFUSED,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_CANCELED:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.CANCELED,
					BCnUserRole.BACK_OFFICE));

		case BACK_OFFICE_MODIFY_STATE_TO_RELEASED:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(BCnCustomerContractState.RELEASED, null));

		case BACK_OFFICE_MODIFY_FIELDS:
		case BACK_OFFICE_MODIFY_FIELDS0:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setAdvertisingSubsidy(false);
					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					// aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() +
					// "+");
				}
			});

		case DEALER_MODIFY_FIELDS1:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
				}
			});

		case KAM_MODIFY_FIELDS1:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					// aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() +
					// "+");
				}
			});

		case BACK_OFFICE_INVALID_MODIFY:
			return new BCcWorkflowStep<>(new BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.BACK_OFFICE_PROCESSING,
					BCnUserRole.DEALER), BCxInvalidDataException.class);

		case BACK_OFFICE_MODIFY_FIELDS1:
			return new BCcWorkflowStep<>(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					// aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() +
					// "+");
				}
			});

		case TERMINATE:
			return new BCcWorkflowStep<>(new BCcTerminalWorkflowStepCommand());

		default:
			break;
		}

		return null;
	}

	private static BCcWorkflowStep<Object> loginStepFor(BCiUserTestParameter aUser) {
		BCcWorkflowStep<Object> workflowStep = new BCcWorkflowStep<>(new BCcLoginWorkflowStepCommand(aUser));
		workflowStep.isStepDataSkipped(true);
		return workflowStep;
	}

	private static BCiWorkflowStep getDummyStep() {

		BCiWorkflowStep dummyStep = new BCcWorkflowStep<>(new BCcWorkflowStepCommand<>() {
			@Override
			public Object execute(Object aParam) {
				return aParam;
			}
		});
		dummyStep.isStepDataSkipped(true);
		return dummyStep;
	}
}
