/**
 * Customer Branch List Browse Tab
 *
 * @author bretislav.kindl
 * @since 06.05.2021
 */
Ext.define('PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerBranchListBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchItemOTOModel',
		'PSAFS.view.admin.customerBranch.CustomerBranchDetailDialog',
		'PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTabController',
		'PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTabModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
	],

	viewModel: { type: 'psafsCustomerBranchListBrowseTabModel' },
	controller: /*  */ 'psafsCustomerBranchListBrowseTabController',

	lazyItems: [{
		xtype: 'psafsCustomerBranchDetailDialog',
		lazyConfigName: 'customerBranchDialog'
	}],

	title: PSAFS.i18n.text.admin.CustomerBranch.tab.TITLE,

	listeners: {
		activate: 'onActivateRefresh',
		datachanged: 'onRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{branchCreationBehavior}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			fit: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel.metadata.customerBranchListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.customerbranch.CustomerBranchItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						cellTooltip: true,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							store: {
								type: 'bcKeyValueStore',
								url: 'customerBranch/readMarketList.json'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.ACTIVE,
						tooltip: PSAFS.i18n.text.ACTIVE,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.CustomerBranch.grid.label.CUSTOMERBRANCHCODE,
						tooltip: PSAFS.i18n.text.admin.CustomerBranch.grid.label.CUSTOMERBRANCHCODE,
						metadata: metaData.customerBranchCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.CustomerBranch.grid.label.EXTERNALCUSTOMERBRANCHCODE,
						tooltip: PSAFS.i18n.text.admin.CustomerBranch.grid.label.EXTERNALCUSTOMERBRANCHCODE,
						metadata: metaData.externalCustomerBranchCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.NAME,
						metadata: metaData.customerBranchName,
						cellTooltip: true
					})
				]
			}
		}
	]
});
