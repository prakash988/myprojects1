/**
 * Financial Approval Authorization Rule BrowseTab Controller
 *
 * @author petr.darbujan
 * @since 18.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalAuthorizationRuleBrowseTabController',

	requires: [
		'Ext.grid.column.Column',
		'PSAFS.IconClassMap'
	],

	uses: [
		'BC.component.form.BooleanCombo',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBrowseViewOTOModel',
		'PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog'
	],


	/**
	 * @param {Ext.view.View} component
	 * @param {Ext.data.Model} record
	 */
	onItemdblclick: function (component, record) {
		this.showDetail(record.getId());
	},

	/**
	 * @param {Ext.button.Button} component
	 */
	onNewClick: function (component) {
		this.showDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.button.Button} component
	 */
	onDetailClick: function (component) {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	/**
	 *
	 * @param {String} id
	 * @param {mode} mode
	 */
	showDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view) {
		this.getView().add({
			xtype: 'psafsFinancialApprovalAuthorizationRuleDialog',
			viewModel: {
				data: {
					authorizationRuleId: id,  //'D:dfa_financial_approval_authorization_rule.financial_approval_authorization_rule_id:1'
					dialogMode: mode,
				}
			},
			listeners: {
				datachanged: 'onAuthorizationRuleDialogDataChanged'
			}
		}).show();
	},

	/**
	 *
	 * @param {BC.data.GridStore} store
	 * @param {BC.modelGen.request.RequestResponseOTOModel} data
	 */
	onGridStoreResponseData: function (store, data) {

		/** @type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBrowseViewOTO} */
		const d = data.data;

		this.getViewModel().set(PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBrowseViewOTOModel.metadata.financialApprovalAuthorizationRuleCreationPermissionLevel.name, d.financialApprovalAuthorizationRuleCreationPermissionLevel);


		let restrictionValueMap;
		for (let i = 0; i < d.data.length; i++) {
			restrictionValueMap = d.data[i].restrictionValueMap
			for (let fName in restrictionValueMap) {
				if (restrictionValueMap.hasOwnProperty(fName)) {
					d.data[i][fName] = d.data[i].restrictionValueMap[fName];
				}
			}
		}
	},

	onAuthorizationRuleDialogDataChanged: function () {
		this.getStore('gridStore').reload();
	},

	/**
	 *
	 * @param cmp
	 * @param modifiedColumns
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGridConfigurationOTO} modificationConfig
	 */
	onBeforeGridReconfigure: function (cmp, modifiedColumns, modificationConfig) {
		let restrictionItem;

		for (let i = 0; i < modificationConfig.mandantRestrictionFieldDefinitionList.length; i++) {
			restrictionItem = modificationConfig.mandantRestrictionFieldDefinitionList[i];

			const newColumn = {
				text: restrictionItem.carUtilizationType.text,
				tooltip: restrictionItem.carUtilizationType.text,
				columns: []
			};
			for (let j = 0; j < restrictionItem.fieldDefinitionList.length; j++) {
				const item = restrictionItem.fieldDefinitionList[j];


				newColumn.columns.push({
					xtype: 'gridcolumn',
					text: item.displayName,
					tooltip: item.tooltip,
					dataIndex: item.systemName,
					hideable: item.hideable,
					sortable: item.sortable,
					filterable: item.filterable,
					width: item.width,

					align: 'center',
					cellTooltip: true,
					style: {
						'text-align': 'center'
					},
					filter: {
						xtype: 'bcBooleanCombo',
						iconMapper: PSAFS.IconClassMap,
						addEmptyValue: true
					},
					renderer: function (value, metaData) {
						let r = '';
						if (value.extendedValueSupported) {
							r =  '<span data-qtip="' + (value.tooltip || value.extendedValue) + '">' + value.extendedValue + '</span>';
						} else {
							if (value.value !== null) {
								const iconClassMapItem = PSAFS.IconClassMap.Boolean.items[value.value.toString()];
								r = '<div data-qtip="' + (value.tooltip || iconClassMapItem.tooltip) + '" class="' + iconClassMapItem.iconClass + '">&nbsp;</div>';
							}
						}
						if (value.conflict) {
							r += ' <div data-qtip="' + value.conflictInfo + '" class="fa fa-exclamation-triangle red">&nbsp;</div>'
						}
						return r;
					}
				});
			}
			modifiedColumns.push(newColumn);
		}
	}
});