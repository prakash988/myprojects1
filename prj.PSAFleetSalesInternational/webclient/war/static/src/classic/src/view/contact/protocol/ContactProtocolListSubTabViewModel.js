/**
 * ContactProtocolSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 15-02-2018
 */
Ext.define('PSAFS.view.contact.protocol.ContactProtocolListSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContactProtocolListSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.contact.ContactProtocolItemOTOModel'
	],

	stores: {
		contactProtocolGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.contact.ContactProtocolItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		editBntBehavior: {
			bind: {
				mode: '{contactDetailTabMode}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}else{
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}

				// return data.selectedRecord ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.DISABLED
			}
		},
		deleteBntBehavior: {
			bind: {
				mode: '{contactDetailTabMode}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return data.selectedRecord ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.DISABLED
			}
		},
		arrowBntBehavior: {
			bind: {
				mode: '{contactDetailTabMode}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				return data.selectedRecord ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.DISABLED
			}
		},
		detailBtnBehavior: {
			bind: {
				mode: '{contactDetailTabMode}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.mode !== BC.utils.BehaviorUtils.modes.view){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}else{
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});