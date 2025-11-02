/**
 * Budget Analysis Browse Tab Controller
 *
 * @author Vivek.gn
 * @since 07-04-2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpBudgetAnalysisBrowseTabController',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onNewDialogSave: function (cmp) {
		let dlg = cmp.up('bcFormDialogWindow'),
			enumValue = dlg.down('bcKeyValueCombo').getValue();
		SDBP.MainTabPanel.openBudgetAnalysisDetailForNew(enumValue);
		dlg.hide();
		dlg.destroy();
	},

	onNewDialogClose: function (cmp) {
		let dlg = cmp.up('bcFormDialogWindow');
		dlg.hide();
		dlg.destroy();
	},

	onBtnNew: function () {
		let me = this,
			v = me.getView(),
			dlgCmp = {
				xtype: 'bcFormDialogWindow',
				closable: false,
				constrain: true,
				modal: true,
				resetOnShow: true,
				title: SDBP.i18n.text.BUDGETANALYSISDETAILTAB_EMPTY_TABNAME_NEUE_BUDGET_ANALYSIS,
				form: {
					xtype: 'bcFormPanel',
					markEditableFields: true,
					buttons: [
						BC.component.Button.createButtonNext({
							handler: 'onNewDialogSave',
							formBind: true
						}),
						BC.component.Button.createButtonClose({
							handler: 'onNewDialogClose'
						})
					],
					items: [
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: SDBP.i18n.text.planning.monetary.budget.analysis.dialog.label.BUDGETANALYSISTYPE,
							allowBlank: false,
							editable: false,
							forceSelection: true,
							store: {
								type: 'bcKeyValueStore',
								tContext: '{tContext}',
								url: 'budget/getAvailableBudgetAnalysisTypeList.json',
								proxy: {
									extraParams: {
										budgetAnalysisType: '{detailData.budgetAnalysisType.id}'
									}
								}
							}
						}
					]
				}
			};
		let dlg = v.add(dlgCmp);
		dlg.show();
	},

	onBtnCopy: function () {
		const vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord');
		if (selectedRecord && selectedRecord.id) {
			SDBP.MainTabPanel.copyBudgetAnalysisDetail(selectedRecord.id);
		}
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord');
		if (selectedRecord && selectedRecord.id) {
			SDBP.MainTabPanel.openBudgetAnalysisDetail(selectedRecord.id, BC.utils.BehaviorUtils.modes.view);
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} response  {
	 */
	onGridStoreResponseData: function (store, response) {
		const vm = this.getViewModel(),
			/** @type {SDBP.budget.analysis.BudgetAnalysisBrowseViewOTO} */
			d = response.data;

		vm.set(SDBP.modelGen.budget.analysis.BudgetAnalysisBrowseViewOTOModel.metadata.budgetAnalysisCreationPermissionLevel.name, d.budgetAnalysisCreationPermissionLevel);
		vm.set(SDBP.modelGen.budget.analysis.BudgetAnalysisBrowseViewOTOModel.metadata.budgetAnalysisCopyingPermissionLevel.name, d.budgetAnalysisCopyingPermissionLevel);

	}
});
