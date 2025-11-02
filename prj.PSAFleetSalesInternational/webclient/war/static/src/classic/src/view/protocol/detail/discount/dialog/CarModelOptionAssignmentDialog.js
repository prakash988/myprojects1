/**
 * Car Model Option Assignment Dialog
 *
 * @author bretislav.kindl
 * @since 01.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarModelOptionAssignmentDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterNumberField',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialogController',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialogViewModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	viewModel: { type: 'psafsCarModelOptionAssignmentDialogViewModel' },
	controller: 'psafsCarModelOptionAssignmentDialogController',

	/**
	 * @event dialogdatachanged
	 * @param {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} arg
	 */

	scrollable: true,
	modal: true,
	width: 1400,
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

	form: {
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		bindToRecord: 'carModelOptionAssignmentDetailData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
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
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.header.CARMODELCODE,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel.metadata.carModelCode,
								renderer: 'carModelRender',
								labelWidth: 200
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.header.CARMODELCODE1,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel.metadata.discountType,
								renderer: 'discountTypeRender',
								labelWidth: 200
							}
						]
					},
					{
						flex: 2,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.header.CARMODELOPTIONCOUNT,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel.metadata.carModelOptionCount,
								labelWidth: 260
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.header.SUMMARYDATA,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel.metadata.summaryData,
								renderer: 'onSummaryDataRender',
								labelWidth: 260
							}
						]
					},
					{
						flex: 1,
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.header.CARLINENAME,
								metadata: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentDetailOTOModel.metadata.carLineCode,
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
					// permissionLevel: '{carModelOptionAssignmentDetailData.viewCarModelOptionAssignmentListPermissionLevel}'
				},
				width: 800,
				style: {
					border: '1px solid LightGray'
				},
				plugins: [{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					getObjectRecordValue: function (recordValue, editorValue) {
						recordValue[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name] = editorValue;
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
				scrollable: true,
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentBrowseViewOTOModel.metadata.carModelOptionListExportPermissionLevel.name
				},
				columns: function () {
					const mItem = PSAFS.modelGen.protocol.carmodel.CarModelOptionAssignmentItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELOPTIONCATEGORYNAME,
							metadata: mItem.carModelOptionCategoryName
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELOPTIONCODE,
							metadata: mItem.carModelOptionCode
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELOPTIONNAME,
							metadata: mItem.carModelOptionName
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.CARMODELOPTIONTYPE,
							metadata: mItem.carModelOptionType
						}),
						{
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.PRICE_RANGE,
							height: 80,
							style: { 'text-align': 'center' },
							columns: [
								getCol({
									text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.MINIMALPRICE,
									tooltip: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.MINIMALPRICE_TOOLTIP,
									metadata: mItem.minimalPrice,
									renderer: 'priceRenderer',
									cellTooltip: true,
									style: { 'text-align': 'center' }
								}),
								getCol({
									text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.MAXIMALPRICE,
									tooltip: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.MAXIMALPRICE_TOOLTIP,
									metadata: mItem.maximalPrice,
									renderer: 'priceRenderer',
									cellTooltip: true,
									style: { 'text-align': 'center' }
								})
							]
						},
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.DISCOUNT,
							metadata: mItem.discount,
							align: 'center',
							flex: 1,
							editor: {
								xtype: 'bcNumberField',
								fieldStyle: 'text-align:center;'
							},
							filter: {
								xtype: 'bcFilterNumberField',
								allowDecimals: true,
								filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
								dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
							},
							renderer: 'discountRenderer'
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.DISCOUNTAMOUNT,
							metadata: mItem.discountAmount,
							align: 'center',
							flex: 1,
							editor: {
								xtype: 'bcNumberField',
								fieldStyle: 'text-align:center;'
							},
							filter: {
								xtype: 'bcFilterNumberField',
								allowDecimals: true,
								filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
								dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
							},
							renderer: 'discountAmountRenderer'
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog.column.SELECTED,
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
									focusenter: function (cmp) {
										const vm = cmp.up('psafsCarModelOptionAssignmentDialog').lookupViewModel();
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
						})
					]
				}
			}
		]
	}
});