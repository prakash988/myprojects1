/**
 * CarModelSetBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarModelSetBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelSetItemOTOModel',
		'PSAFS.view.admin.model.CarModelSetBrowseTabController',
		'PSAFS.view.admin.model.CarModelSetBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.admin.model.CarModelSetDetailTab',
	],

	viewModel: { type: 'psafsCarModelSetBrowseTabViewModel' },
	controller: /*  */ 'psafsCarModelSetBrowseTabController',

	title: PSAFS.i18n.text.admin.model.title.CAR_MODEL_SET,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	getCarModelSetDetailTabConfig: function () {
		return { xtype: 'psafsCarModelSetDetailTab' };
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.admin.model.btn.CREATE_MODEL_SET,
			handler: 'onCreateModelSet',
			modeBehavior: null,
			bind: {
				behavior: '{createModelSetBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel.metadata.carModelSetListExportPermissionLevel.name
			},
			columns: function () {
				var metaData = PSAFS.modelGen.admin.CarModelSetItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;


				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							forceSelection: true,
							bind: {
								store: '{marketNameStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: metaData.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'admin/readAvailableFilterMandantListForCarModelSet.json'
						},
					}),
					getCol({
						text: PSAFS.i18n.text.common.column.text.ORIGIN_TYPE,
						tooltip: PSAFS.i18n.text.common.column.tooltip.ORIGIN_TYPE,
						metadata: metaData.originType,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							iconMapper: PSAFS.IconClassMap,
							matchFieldWidth: false,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.IS_USED,
						tooltip: PSAFS.i18n.text.admin.model.field.label.IS_USED,
						metadata: metaData.used,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.DISPLAY_TO_DEALER,
						tooltip: PSAFS.i18n.text.DISPLAY_TO_DEALER,
						metadata: metaData.availableForDealers,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.YEAR,
						tooltip: PSAFS.i18n.text.admin.model.field.label.YEAR,
						format: BC.utils.NumberUtils.formats.NONE,
						metadata: metaData.year,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_TYPE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_TYPE,
						metadata: metaData.carModelSetType,
						renderer: function (val) {
							return Ext.isObject(val) ? val.text : val;
						},
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/readAvailableCarModelTypeListForFilter.json'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_CODE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_CODE,
						metadata: metaData.carModelSetCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_NAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_NAME,
						metadata: metaData.carModelSetName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_COUNT,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_COUNT,
						metadata: metaData.carModelCount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_DESCRIPTION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_DESCRIPTION,
						metadata: metaData.carModelSetDescription,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
				]
			}  //columns end
		}  // browseGrid end
	]
});
