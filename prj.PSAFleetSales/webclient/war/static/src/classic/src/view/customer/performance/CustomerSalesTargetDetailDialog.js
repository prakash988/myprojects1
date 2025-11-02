/**
 * CustomerSalesTargetDetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 14-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerSalesTargetDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSalesTargetDetailDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.feature.Summary',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel',
		'PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel',
		'PSAFS.view.customer.performance.CustomerSalesTargetDetailDialogController',
		'PSAFS.view.customer.performance.CustomerSalesTargetDetailDialogViewModel'
	],

	viewModel: { type: 'psafsCustomerSalesTargetDetailDialogViewModel' },
	controller: 'psafsCustomerSalesTargetDetailDialogController',

	width: 565,
	height: 570,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	bind: {
		mode: '{customerSalesTargetDialogMode}'
	},

	title: PSAFS.i18n.text.customer.performance.title.SALES_TARGET,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogRecord',
		markEditableFields: true,
		requiredFieldMarker: false,
		buttons: [
			PSAFS.component.Button.createButtonCopy({
				handler: 'onCopyActual',
				text: PSAFS.i18n.text.customer.performance.btn.COPYACTUAL,
				tooltip: PSAFS.i18n.text.customer.performance.btn.tooltip.COPYACTUAL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCopy({
				handler: 'onCopyTarget',
				text: PSAFS.i18n.text.customer.performance.btn.COPYTARGET,
				tooltip: PSAFS.i18n.text.customer.performance.btn.tooltip.COPYTARGET,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSaveDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true
			}),
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEditDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{editBtnModeBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		defaults: {
			xtype: 'bcDisplayField',
			height: 14,
			labelWidth: 80,
			margin: '2 0'
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
				metadata: PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.businessCustomerNumber,
				labelStyle: 'font-weight: bold',
				renderer: function (val) {
					return '<strong>' + val + '</strong>'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
				metadata: PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.customerName
			},
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
				metadata: PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.streetAndNumber
			},
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
				metadata: PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.zipAndCity
			},
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: PSAFS.modelGen.customer.performance.CustomerSalesTargetDetailOTOModel.metadata.phone
			},
			{
				xtype: 'bcGridPanel',
				gridConfig: null,
				style: 'border: 1px solid #ccccce',
				reference: 'salesTargetGrid',
				bind: {
					store: '{salesTargetGridStore}'
				},
				plugins: [{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					listeners: {
						beforeedit: 'onBeforeCellEdit'
					}
				}],
				features: [{
					ftype: 'summary'
				}],
				border: false,
				height: 368,
				autoScroll: true,
				viewConfig: {
					getRowClass: function (record, index) {
						return (index % 2 === 0) ? null : 'yellow-grid-row';
					}
				},
				columns: function () {
					var getCol = BC.utils.ClassicGridUtils.getColumnByType,
						fCustomerSalesTargetItemOTO = PSAFS.modelGen.customer.performance.CustomerSalesTargetItemOTOModel.metadata;

					return [
						getCol({
							metadata: fCustomerSalesTargetItemOTO.monthName,
							text: PSAFS.i18n.text.customer.performance.field.label.MONTH,
							flex: 1,
							sortable: false,
							menuDisabled: true,
							cellTooltip: true
						}),
						getCol({
							metadata: fCustomerSalesTargetItemOTO.previousYearActual,
							cellTooltip: true,
							align: 'center',
							width: 75,
							sortable: false,
							menuDisabled: true,
							summaryType: 'sum',
							bind: {
								text: Ext.String.format('{0} {1}', PSAFS.i18n.text.customer.performance.field.label.ACTUAL, '{previousYear}')
							}
						}),
						getCol({
							metadata: fCustomerSalesTargetItemOTO.previousYearTarget,
							cellTooltip: true,
							align: 'center',
							width: 75,
							sortable: false,
							menuDisabled: true,
							summaryType: 'sum',
							bind: {
								text: Ext.String.format('{0} {1}', PSAFS.i18n.text.customer.performance.field.label.TARGET, '{previousYear}')
							},
							renderer: function (val) {
								return val === 0 ? null : val
							}
						}),
						getCol({
							metadata: fCustomerSalesTargetItemOTO.selectedYearActual,
							cellTooltip: true,
							align: 'center',
							width: 75,
							sortable: false,
							menuDisabled: true,
							summaryType: 'sum',
							bind: {
								text: Ext.String.format('{0} {1}', PSAFS.i18n.text.customer.performance.field.label.ACTUAL, '{selectedYear}')
							}
						}),
						getCol({
							metadata: fCustomerSalesTargetItemOTO.selectedYearTarget,
							showEditIcon: true,
							editor: {
								xtype: 'bcNumberField',
								fieldStyle: 'text-align:center;',
								minValue: 0
							},
							align: 'center',
							width: 75,
							summaryType: 'sum',
							renderer: function (value, meta) {   //bcCellEditingPlugin is not adding this class to td, so append class to td.
								meta.tdCls += ' bc-editable-cell';
								return value === 0 ? null : value;
							},
							bind: {
								text: Ext.String.format('{0} {1}', PSAFS.i18n.text.customer.performance.field.label.TARGET, '{selectedYear}')
							}
						})
					]
				}
			}
		]
	}
});