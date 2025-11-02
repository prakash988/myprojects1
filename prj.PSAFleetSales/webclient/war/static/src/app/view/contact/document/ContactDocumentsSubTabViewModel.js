/**
 * ContactDocumentsSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 02-01-2018
 */
Ext.define('PSAFS.view.contact.document.ContactDocumentsSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContactDocumentsSubTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.common.DataDocumentItemOTOModel'
	],

	stores: {
		contactDocumentGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.common.DataDocumentItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		editBtnBehavior: {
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
		deleteBtnBehavior: {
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
		arrowBtnBehavior: {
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

				return data.selectedRecord ? BC.utils.BehaviorUtils.behaviors.ENABLED : BC.utils.BehaviorUtils.behaviors.DISABLED
			}
		}
	},

    data: {
		fileChanged: false,
		selectedRecord: null,
		documentRecord: null,
		documentName: null,
		documentDialogData: null,
		fileUploadFieldValue: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});