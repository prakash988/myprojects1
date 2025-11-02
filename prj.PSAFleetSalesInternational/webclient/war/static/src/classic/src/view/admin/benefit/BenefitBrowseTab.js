/**
 * Benefit Browse Tab
 *
 * @author Vivek.gn
 * @since 27-05-2021
 */
Ext.define('PSAFS.view.admin.benefit.BenefitBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsBenefitBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.benefit.BenefitBrowseViewOTOModel',
		'PSAFS.modelGen.admin.benefit.BenefitItemOTOModel',
		'PSAFS.view.admin.benefit.BenefitBrowseTabController',
		'PSAFS.view.admin.benefit.BenefitBrowseTabViewModel',
		'PSAFS.view.admin.benefit.BenefitDetailDialog'
	],

	viewModel: { type: 'psafsBenefitBrowseTabViewModel' },
	controller: /*  */ 'psafsBenefitBrowseTabController',

	title: PSAFS.i18n.text.admin.benefit.TITLE,

	lazyItems: [{ xtype: 'psafsBenefitDetailDialog', lazyConfigName: 'benefitDetailDialog' }],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.BenefitGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.benefit.BenefitBrowseViewOTOModel.metadata.benefitListExportPermissionLevel.name
			},
			flex: 1,
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'createNewBenefit',
						bind: {
							permissionLevel: '{benefitCreationPermissionLevel}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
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
				itemdblclick: 'onBtnDetail'
			},

			columns: function () {
				const m = PSAFS.modelGen.admin.benefit.BenefitItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: m.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/readAvailableMarketList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.benefit.field.BENEFITCODE,
						tooltip: PSAFS.i18n.text.admin.benefit.tooltip.BENEFITCODE,
						metadata: m.benefitCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.benefit.field.BENEFIT,
						tooltip: PSAFS.i18n.text.admin.benefit.tooltip.BENEFIT,
						metadata: m.benefitName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.benefit.field.DESCRIPTION,
						tooltip: PSAFS.i18n.text.admin.benefit.tooltip.DESCRIPTION,
						metadata: m.defaultDescription,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(m.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(m.createdByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(m.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(m.changedByUserName),
				]
			}
		}
	]
});
