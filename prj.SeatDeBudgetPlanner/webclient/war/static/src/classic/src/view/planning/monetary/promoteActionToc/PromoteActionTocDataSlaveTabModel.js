/**
 * Promote Action Toc Data Slave Tab Model
 *
 * @author bretislav.kindl
 * @since 20.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpPromoteActionTocDataSlaveTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocTextBlockItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocTextBlockItemOTOModel',
			proxy: { type: 'memory' }
		}
	},

	formulas: {
		deleteBtnModeBehavior: function (get) {
			const selectedRecord = get('selectedRecord'),
				promoteActionTocData = get('promoteActionTocData');
			if(Ext.isEmpty(promoteActionTocData) || !promoteActionTocData.hasOwnProperty('promoteActionTocDataModificationPermissionLevel') || !BC.utils.BehaviorUtils.isEnabled(promoteActionTocData.promoteActionTocDataModificationPermissionLevel) || Ext.isEmpty(selectedRecord)){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
		},

		upBtnModeBehavior: function (get) {
			const selectedRecord = get('selectedRecord'),
				promoteActionTocData = get('promoteActionTocData');
			if(Ext.isEmpty(promoteActionTocData) || !promoteActionTocData.hasOwnProperty('promoteActionTocDataModificationPermissionLevel') || !BC.utils.BehaviorUtils.isEnabled(promoteActionTocData.promoteActionTocDataModificationPermissionLevel) || Ext.isEmpty(selectedRecord)){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			if(this.getStore('gridStore').indexOf(selectedRecord) === 0){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
		},

		downBtnModeBehavior: function (get) {
			const selectedRecord = get('selectedRecord'),
				promoteActionTocData = get('promoteActionTocData');
			if(Ext.isEmpty(promoteActionTocData) || !promoteActionTocData.hasOwnProperty('promoteActionTocDataModificationPermissionLevel') || !BC.utils.BehaviorUtils.isEnabled(promoteActionTocData.promoteActionTocDataModificationPermissionLevel) || Ext.isEmpty(selectedRecord)){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			if(this.getStore('gridStore').indexOf(selectedRecord) >= this.getStore('gridStore').getData().items.length - 1){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
		},

		addNewRowBtnModeBehavior: function (get) {
			const promoteActionTocData = get('promoteActionTocData');
			if(Ext.isEmpty(promoteActionTocData) || !promoteActionTocData.hasOwnProperty('promoteActionTocDataModificationPermissionLevel') || !BC.utils.BehaviorUtils.isEnabled(promoteActionTocData.promoteActionTocDataModificationPermissionLevel)){
				return BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled;
			}
			return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
		},
	},

	data: {
		selectedRecord: null,
		promoteActionTocData: null,
		tabMode: BC.utils.BehaviorUtils.modes.view
	}
});