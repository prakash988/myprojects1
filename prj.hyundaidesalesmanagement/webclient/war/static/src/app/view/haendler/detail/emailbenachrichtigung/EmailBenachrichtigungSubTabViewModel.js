/**
 * Haendler detail tab view model
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 * @abstract
 */
Ext.define('HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmEmailBenachrichtigungSubTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.haendler.HaendlerDetailEmailBenachrichtigungOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'haendler/readHaendlerDetailEmailBenachrichtigung.json',
			model: 'HDSM.modelGen.haendler.HaendlerDetailEmailBenachrichtigungOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					idHaendler: '{idHaendler}'
				},
				reader: {
					rootProperty: 'data.' + HDSM.modelGen.haendler.HaendlerDetailEmailBenachrichtigungOTOModel.metadata.haendlerEmailRegistrationList.name
				}
			}
		}
	},

	formulas: {
		btnHidden: {
			bind: {
				slaveTabMode: '{slaveTabMode}'
			},
			get: function (data) {
				return data.slaveTabMode === BC.utils.BehaviorUtils.modes.view;
			}
		},
		modifySubtab: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'emailBenachrichtigungModificationPermissionLevel',
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

	data: {
		selectedRecord: null,
		slaveTabMode: BC.utils.BehaviorUtils.modes.view,
		emailValue: null,
		editEmailMode: BC.utils.BehaviorUtils.modes.view,
		emailBenachrichtigungModificationPermissionLevel: undefined
	}
});
