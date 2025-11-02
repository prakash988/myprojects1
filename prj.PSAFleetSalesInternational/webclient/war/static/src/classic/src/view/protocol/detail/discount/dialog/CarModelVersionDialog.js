/**
 * Car Model Version Dialog
 *
 * @author bretislav.kindl
 * @since 14.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarModelVersionDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterNumberField',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.container.Container',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.IntegerCellValueOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialogController',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialogViewModel'
	],

	viewModel: { type: 'psafsCarModelVersionDialogViewModel' },
	controller: /* **/ 'psafsCarModelVersionDialogController',

	scrollable: true,
	modal: true,
	width: 1470,
	height: 700,
	closable: false,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},

	listeners: {
		render: 'onRefresh'
	},

	/**
	 * @event dialogdatachanged
	 * @param {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} arg
	 */

	form: {
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		bindToRecord: 'carModelVersionDetailData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel'
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				style: 'border: 2px solid gray;',
				margin: '0 0 10 0',
				padding: '0 10',
				height: 68,
				defaults: {
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					flex: 1,
					defaults: {
						xtype: 'bcDisplayField',
						labelStyle: 'font-weight: bold;'
					}
				},
				items: [
					{
						flex: 3,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARMODELCODE,
								bind:{
									fieldLabel: '{carModelCodeLabel}'
								},
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel.metadata.carModelCode,
								renderer: 'carModelRender',
								labelWidth: 200
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARCOUNT,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel.metadata.carCount,
								labelWidth: 200
							}
						]
					},
					{
						flex: 2,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARMODELVERSIONCOUNT,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel.metadata.carModelVersionCount,
								labelWidth: 280
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.SUMMARYDATA,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel.metadata.summaryData,
								renderer: 'onSummaryDataRender',
								labelWidth: 280
							}
						]
					},
					{
						flex: 1,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARLINENAME,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentDetailOTOModel.metadata.carLineName,
								labelWidth: 120
							}
						]
					}
				]
			},
			{
				xtype: 'bcBrowseGridPanel',
				height: 500,
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selectedRecord}',
					//Problem with GridHeaderFilterPlugin setWidth, when permissionLevel: HIDDEN
					// permissionLevel: '{carModelVersionDetailData.viewCarModelVersionAssignmentListPermissionLevel}'
				},
				style: {
					border: '1px solid LightGray'
				},
				flex: 1,
				plugins: [{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					getObjectRecordValue: function (recordValue, editorValue) {
						recordValue[PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name] = editorValue;
						return recordValue;
					},
					beforeEdit: function (field) {
						field.value = field.originalValue.value;
					},
					listeners: {
						beforeedit: 'onBeforeCellEdit',
						edit: 'onCellEdit'
					}
				}],
				features: [{
					ftype: 'bcRecordSummaryFeature',
					dock: 'bottom'
				}],
				scrollable: true,
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel.metadata.carModelVersionListExportPermissionLevel.name
				},
				viewConfig: {
					rowTpl: [
						'{%',
						'var dataRowCls = values.recordIndex === -1 ? "" : " ' + Ext.baseCSSPrefix + 'grid-row";',
						'%}',
						'<tr class="{[values.rowClasses.join(" ")]}',
						'<tpl if="values.record.get(\'isSelected\').value">',
						'car-model-version-row-is-selected',
						'</tpl>',
						'{[dataRowCls]}"',
						' role="{rowRole}" {rowAttr:attributes}>',
						'<tpl for="columns">' +
						'{%',
						'parent.view.renderCell(values, parent.record, parent.recordIndex, parent.rowIndex, xindex - 1, out, parent)',
						'%}',
						'</tpl>',
						'</tr>',
						{
							priority: 0
						}
					]
				},
				columns: function () {
					var mItem = PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.column.ISSELECTED,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.ISSELECTED,
							metadata: mItem.isSelected,
							filter: {
								xtype: 'bcBooleanCombo',
								iconMapper: PSAFS.IconClassMap,
								addEmptyValue: true
							},
							editor: {
								xtype: 'bcCheckBox',
								cls: 'grid-boolean-checkbox-editor',
								listeners: {
									focusenter: function(cmp){
										const vm = cmp.up('psafsCarModelVersionDialog').lookupViewModel();
											vm.set('editingFlag', true);
											let editor = cmp.up('celleditor');
											editor.editing = true;
											editor.completeEdit();
									}
								}
							},
							align: 'center',
							style: {
								'text-align': 'center'
							},
							renderer: 'onIsSelectedRenderer'
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARCOUNT,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARCOUNT,
							metadata: mItem.carCount,
							align: 'center',
							editor: {
								xtype: "bcNumberField",
								fieldStyle: 'text-align:center;',
								listeners: {
									specialkey: function(field, e){
										if(e.getKey() === 9){//check for tab key
											e.stopEvent();
											return false;
										}
										return true;
									}
								}
							},
							summaryType: 'record',
							summaryRenderer: function (value) {
								return Ext.isObject(value) ? value.value : value;
							},
							filter: {
								xtype: 'bcFilterNumberField',
								allowDecimals: true,
								filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
								dataType: BC.utils.ComponentConstants.dataTypes.Integer
							},
							renderer: 'onCarCountRenderer'
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LCDVCODE,
							bind: {
								text: '{carModelVersionCodeText}'
							},
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.LCDVCODE1,
							metadata: mItem.carModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELVERSIONNAME,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELVERSIONNAME,
							metadata: mItem.carModelVersionName,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.STATE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.STATE,
							metadata: mItem.state,
							renderer: 'carModelAttributeStateRenderer',
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COMMERCIAL_CAR_MODEL_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COMMERCIAL_CAR_MODEL_CODE,
							metadata: mItem.commercialCarModelCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COMMERCIAL_CAR_MODEL_VERSION_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COMMERCIAL_CAR_MODEL_VERSION_CODE,
							metadata: mItem.commercialCarModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LOGISTIC_CAR_MODEL_VERSION_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.LOGISTIC_CAR_MODEL_VERSION_CODE,
							metadata: mItem.logisticCarModelVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CAR_MODEL_SERIE_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CAR_MODEL_SERIE_CODE,
							metadata: mItem.carModelSerieCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CAR_MODEL_SPECIAL_SERIE_CODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CAR_MODEL_SPECIAL_SERIE_CODE,
							metadata: mItem.carModelSpecialSerieCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARBODYCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARBODYCODE,
							metadata: mItem.carBodyCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARDESIGNCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARDESIGNCODE,
							metadata: mItem.carDesignCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARENGINECODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARENGINECODE,
							metadata: mItem.carEngineCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARGEARBOXCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARGEARBOXCODE,
							metadata: mItem.carGearBoxCode
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.COUNTRYCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.COUNTRYCODE,
							metadata: mItem.countryCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CUSTOMERSEGMENTCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CUSTOMERSEGMENTCODE,
							metadata: mItem.customerSegmentCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELYEARCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELYEARCODE,
							metadata: mItem.carModelYearCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELYEARVERSIONCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARMODELYEARVERSIONCODE,
							metadata: mItem.carModelYearVersionCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARUTILIZATIONCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARUTILIZATIONCODE,
							metadata: mItem.carUtilizationCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARFUELTYPECODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARFUELTYPECODE,
							metadata: mItem.carFuelTypeCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARTAXCODE,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.CARTAXCODE,
							metadata: mItem.carTaxCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.PROFITABILITYSTUDYOPTIONCOUNT,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.PROFITABILITYSTUDYOPTIONCOUNT,
							metadata: mItem.profitabilityStudyOptionCount,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.PROFITABILITYSTUDYOPTIONCODES,
							tooltip: PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.tooltip.PROFITABILITYSTUDYOPTIONCODES,
							metadata: mItem.profitabilityStudyOptionCodes,
							cellTooltip: true
						})
					]
				}
			}
		]
	}
});