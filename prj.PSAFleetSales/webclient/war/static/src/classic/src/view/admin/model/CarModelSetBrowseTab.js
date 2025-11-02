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
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Action',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelSetItemOTOModel',
		'PSAFS.view.admin.model.CarModelSetBrowseTabController',
		'PSAFS.view.admin.model.CarModelSetBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.admin.model.CarModelSetDetailTab',
		'PSAFS.view.admin.common.ContractConditionGenerationDialog'
	],

	viewModel: { type: 'psafsCarModelSetBrowseTabViewModel' },
	controller: /*  */ 'psafsCarModelSetBrowseTabController',

	title: PSAFS.i18n.text.admin.model.title.CAR_MODEL_SET,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},
	lazyItems: [
		{
			xtype: 'psafsContractConditionGenerationDialog',
			lazyConfigName: 'contractConditionGenDialog'
		}
	],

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
					getCol = BC.utils.ClassicGridUtils.getColumnByType,
					excelColumn = getCol({
						xtype: 'actioncolumn',
						sortable: false,
						menuDisabled: true,
						hideable: false,
						text: PSAFS.i18n.text.admin.model.field.label.CONDITIONS_TEMPLATE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CONDITIONS_TEMPLATE,
						filter: null,
						metadata: metaData.carModelSetId,
						cellTooltip: '',
						width: 50,
						style: 'width:100%; text-align: center !important',
						items: [{
							iconCls: 'x-fa fa-file-excel-o center-content icon-red',
							handler: function (grid, rowIndex) {
								var dlg = grid.up('psafsCarModelSetBrowseTab').getContractConditionGenDialog();

								dlg.carModelSetId = grid.getStore().getAt(rowIndex).get('carModelSetId');
								dlg.show();
							}
						}]
					});

				delete excelColumn.filter;

				return [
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
						text: PSAFS.i18n.text.admin.model.field.label.YEAR,
						tooltip: PSAFS.i18n.text.admin.model.field.label.YEAR,
						format: BC.utils.ComponentConstants.numberFormat.none,
						metadata: metaData.year,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_TYPE ,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_TYPE ,
						metadata: metaData.carModelSetType,
						renderer: function (val) {
							return Ext.isObject(val) ? val.text: val;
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
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CREATED_BY_USERNAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CREATED_BY_USERNAME,
						metadata: metaData.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CREATED_AT,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CREATED_AT,
						metadata: metaData.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CHANGED_BY_USERNAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CHANGED_BY_USERNAME,
						metadata: metaData.changedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CHANGED_AT,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CHANGED_AT,
						metadata: metaData.changedAt,
						cellTooltip: true
					}),
					excelColumn
				]
			}  //columns end
		}  // browseGrid end
	]
});
