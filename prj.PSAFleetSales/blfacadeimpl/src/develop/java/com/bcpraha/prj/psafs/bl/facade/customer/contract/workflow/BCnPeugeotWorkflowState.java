package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import com.bcpraha.common.test.nlfsa.BCiAutomatonState;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;

/**
 * <p>
 * Title: {@link BCnPeugeotWorkflowState}
 * </p>
 * <p>
 * Description: Peugeot customer contract workflow state representation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 27. 1. 2014 9:19:56
 * @version $Rev$
 */
public enum BCnPeugeotWorkflowState implements BCiAutomatonState<BCiWorkflowStep> {

	START {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_START_LOGIN, KAM_START_LOGIN, BACK_OFFICE_START_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("START");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	DEALER_START_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_CREATE_APPLIED_DEALER, DEALER_CREATE_APPLIED_KAM);
		}

		@Override
		public double getProbabilityModifier() {
			return 2.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_START_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_CREATE_APPLIED_DEALER {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 1;
			return createStateArray(DEALER_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 3.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_CREATE_APPLIED_DEALER");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_CREATE_APPLIED_KAM {
		
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 1;
			return createStateArray(KAM_LOGIN, DEALER_INVALID_MODIFY);
		}
		
		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}
		
		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_CREATE_APPLIED_KAM");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_INVALID_MODIFY {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_LOGIN);
		}
		
		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}
		
		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_INVALID_MODIFY");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_START_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_CREATE_RECOMMENDED);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_START_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_CREATE_RECOMMENDED {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 2;
			return createStateArray(BACK_OFFICE_LOGIN, KAM_INVALID_MODIFY);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_CREATE_RECOMMENDED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_INVALID_MODIFY {
		
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_LOGIN);
		}
		
		@Override
		public double getProbabilityModifier() {
			return 2.0;
		}
		
		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_MODIFY_INVALID");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_START_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(
					BACK_OFFICE_CREATE_RELEASED,
					BACK_OFFICE_CREATE_SENT_TO_KAM,
					BACK_OFFICE_CREATE_BACK_OFFICE_PROCESSING,
					BACK_OFFICE_CREATE_SENT_TO_CUSTOMER);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_START_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_CREATE_RELEASED {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 6;
			return createStateArray(LOGIN1);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_CREATE_RELEASED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_CREATE_SENT_TO_KAM {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 4;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_CREATE_SENT_TO_KAM");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_CREATE_BACK_OFFICE_PROCESSING {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 3;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_CREATE_BACK_OFFICE_PROCESSING");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_CREATE_SENT_TO_CUSTOMER {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 5;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_CREATE_SENT_TO_CUSTOMER");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	DEALER_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_MODIFY_FIELDS, DEALER_MODIFY_RESPONSIBLE_ROLE_TO_KAM);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_MODIFY_FIELDS {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_MODIFY_FIELDS");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_MODIFY_RESPONSIBLE_ROLE_TO_KAM {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_MODIFY_RESPONSIBLE_ROLE_TO_KAM");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_MODIFY_STATE, KAM_MODIFY_FIELDS, KAM_INVALID_MODIFY1);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_MODIFY_STATE {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_MODIFY_STATE_TO_RECOMMENDED);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_MODIFY_STATE");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_MODIFY_STATE_TO_RECOMMENDED {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 2;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_MODIFY_STATE_TO_RECOMMENDED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_MODIFY_FIELDS {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 2;
			return createStateArray(KAM_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_MODIFY_FIELDS");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	KAM_INVALID_MODIFY1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_LOGIN);
		}
		
		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}
		
		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_INVALID_MODIFY1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_LOGIN {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_MODIFY_STATE, BACK_OFFICE_MODIFY_FIELDS);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_LOGIN");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_BACK_OFFICE, BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_KAM);
		}

		@Override
		public double getProbabilityModifier() {
			return 3.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_KAM {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			if (status == 2) {
				return createStateArray(BACK_OFFICE_LOGIN, KAM_LOGIN);
			}
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 2.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_KAM");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_BACK_OFFICE {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_RESPONSIBLE_ROLE_TO_BACK_OFFICE");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE {

		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(
					BACK_OFFICE_MODIFY_STATE_TO_BACK_OFFICE_PROCESSING,
					BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_KAM,
					BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_CUSTOMER,
					BACK_OFFICE_MODIFY_STATE_TO_RELEASED,
					BACK_OFFICE_MODIFY_STATE_TO_REFUSED,
					BACK_OFFICE_MODIFY_STATE_TO_CANCELED);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.5;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_BACK_OFFICE_PROCESSING {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 3;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_BACK_OFFICE_PROCESSING");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_KAM {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 4;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_KAM");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_CUSTOMER {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 5;
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_SENT_TO_CUSTOMER");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_REFUSED {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 9;
			return createStateArray(BACK_OFFICE_MODIFY_FIELDS0);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_REFUSED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_CANCELED {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 10;
			return createStateArray(BACK_OFFICE_MODIFY_FIELDS0);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_CANCELED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_STATE_TO_RELEASED {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			status = 6;
			return createStateArray(LOGIN1);
		}

		@Override
		public double getProbabilityModifier() {
			return 3.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_STATE_TO_RELEASED");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_FIELDS0 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(TERMINATE);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_FIELDS0");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_MODIFY_FIELDS {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_LOGIN);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_FIELDS");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	LOGIN1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_LOGIN1, KAM_LOGIN1, BACK_OFFICE_LOGIN1);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("LOGIN1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	DEALER_LOGIN1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(DEALER_MODIFY_FIELDS1);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_LOGIN1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	DEALER_MODIFY_FIELDS1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(LOGIN1, TERMINATE);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("DEALER_MODIFY_FIELDS1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	KAM_LOGIN1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(KAM_MODIFY_FIELDS1);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_LOGIN1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	KAM_MODIFY_FIELDS1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(LOGIN1, TERMINATE);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("KAM_MODIFY_FIELDS1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	BACK_OFFICE_LOGIN1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(BACK_OFFICE_MODIFY_FIELDS1, BACK_OFFICE_INVALID_MODIFY);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_LOGIN1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	BACK_OFFICE_INVALID_MODIFY {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(LOGIN1, TERMINATE);
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_INVALID_MODIFY");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},
	
	BACK_OFFICE_MODIFY_FIELDS1 {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return createStateArray(LOGIN1, TERMINATE);
		}
		
		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}
		
		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("BACK_OFFICE_MODIFY_FIELDS1");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	},

	TERMINATE {
		@Override
		public BCiAutomatonState<BCiWorkflowStep>[] getPossibleFollowups() {
			return null;
		}

		@Override
		public double getProbabilityModifier() {
			return 1.0;
		}

		@Override
		public BCiWorkflowStep getStateObject() {
			System.out.println("TERMINATE");
			return BCsCustomerContractWorkflowStepFactory.getWorkflowStepFor(this);
		}
	};

	private static int status = 0;

	private static BCiAutomatonState<BCiWorkflowStep>[] createStateArray(BCnPeugeotWorkflowState... aStates) {
		return aStates;
	}
}
