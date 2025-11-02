/**
 * KamDistrictBrowseTab
 *
 * @author priyanka.khatawate
 * @since 04-02-2021
 */
Ext.define('PSAFS.view.admin.kamDistrict.KamDistrictBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsKamDistrictBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.kamdistrict.KamDistrictBrowseViewOTOModel',
		'PSAFS.modelGen.admin.kamdistrict.KamDistrictItemOTOModel',
		'PSAFS.view.admin.kamDistrict.KamDistrictBrowseTabController',
		'PSAFS.view.admin.kamDistrict.KamDistrictBrowseTabViewModel',
		'PSAFS.view.admin.kamDistrict.KamDistrictDetailDialog'
	],

	viewModel: { type: 'psafsKamDistrictBrowseTabViewModel' },
	controller: /*  */ 'psafsKamDistrictBrowseTabController',

	title: PSAFS.i18n.text.KAM_DISTRICTS,

	lazyItems: [{ xtype: 'psafsKamDistrictDetailDialog', lazyConfigName: 'kamDistrictDetailDialog' }],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.KamDistrictGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.kamdistrict.KamDistrictBrowseViewOTOModel.metadata.kamDistrictListExportPermissionLevel.name
			},
			flex: 1,
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'createNewKamDistrict',
						text: PSAFS.i18n.text.CREATE_KAM_DISTRICT,
						bind: {
							permissionLevel: '{kamDistrictCreationPermissionLevel}'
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
				const m = PSAFS.modelGen.admin.kamdistrict.KamDistrictItemOTOModel.metadata,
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
								url: 'kamDistrict/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.KAMDISTRICTNAME_NAME,
						tooltip: PSAFS.i18n.text.KAMDISTRICTNAME_NAME,
						metadata: m.kamDistrictName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.RESPONSIBLEUSERNAME_KAM,
						tooltip: PSAFS.i18n.text.RESPONSIBLEUSERNAME_KAM,
						metadata: m.responsibleUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.INCLUDED_ZIP_CODES1,
						tooltip: PSAFS.i18n.text.INCLUDED_ZIP_CODES1,
						metadata: m.includedZipRules,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.EXCLUDED_ZIP_CODES,
						tooltip: PSAFS.i18n.text.EXCLUDED_ZIP_CODES,
						metadata: m.excludedZipRules,
						cellTooltip: true
					})
				]
			}
		}
	]
});
