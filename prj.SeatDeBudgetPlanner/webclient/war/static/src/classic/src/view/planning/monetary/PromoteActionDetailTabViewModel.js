/**
 * PromoteActionDetail Tab ViewModel
 *
 * @author vivek.gn
 * @since 8/1/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionInfoItemOTOModel'
	],

	stores: {
		promoteActionDetailHeaderGridStore: {
			type: 'bcGridStore',
			model: 'SDBP.modelGen.planning.monetary.action.PromoteActionVersionInfoItemOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {

		tabTitle: {
			bind: '{promoteActionRecord.' + SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionName.name + '}',
			get: function (val) {
				return val ? val : SDBP.i18n.text.NEUE_FORDER_AKTION;
			}
		},

		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionDeletionPermissionLevel.name
		),
	},

	/**
	 * @returns {boolean}
	 */
	isCreateMode: function () {
		return (this.get('tabMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		promoteActionId: undefined,       //@param {String} BCcDataId
		promoteActionVersionId: null,
		tabMode: undefined,               //@param {String} behaviour mode for this tab
		promoteActionRecord: undefined,
		selectedRecord: null,
		promoteActionDeletionPermissionLevel: null,
		changeTimestamp: null,
		baseDataAction: null,
		slaveTabPanelMode: null
	}
});
