/**
 * ContactPartnerListSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.ContactPartnerListSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContactPartnerListSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.contact.ContactDetailOTOModel',
		'PSAFS.modelGen.contact.ContactParticipantOTOModel'
	],

	stores: {
		contactPartnerListGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.contact.ContactParticipantOTOModel',
			proxy: {
				type: 'memory'
			}
		}
    },
	formulas: {
		createBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.customerOrDealerPersonCreationPermissionLevel.name,
			'contactDetailData'
		),

		editBtnBehavior: {
			bind: {
				customerOrDealerPersonsModificationPermissionLevel: '{customerOrDealerPersonsModificationPermissionLevel}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.customerOrDealerPersonsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				else if (data.customerOrDealerPersonsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || Ext.isEmpty(data.selectedRecord)){
					return BC.utils.BehaviorUtils.behaviors.DISABLED
				}

				else{
					return BC.utils.BehaviorUtils.behaviors.ENABLED
				}
			}
		},

		createOtherPersonBtnBehavior: {
			get: function (get) {
				var contactPersonCreationPermissionLevel = get('contactDetailData.contactPersonCreationPermissionLevel'),
					tabMode = get('contactDetailTabMode');

				return contactPersonCreationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name ? BC.utils.BehaviorUtils.behaviors.HIDDEN :
					tabMode === BC.utils.BehaviorUtils.modes.view ? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED
			}
		}
	},


    data: {
		selectedRecord: null,
		contactParticipantList: [],
		createOtherPersonBtnBehavior: null
	}
});