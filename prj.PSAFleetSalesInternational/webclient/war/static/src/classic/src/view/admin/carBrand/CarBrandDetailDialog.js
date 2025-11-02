/**
 * Car Brand Detail Dialog
 *
 * @author Vivek.gn
 * @since 09-04-2021
 */
Ext.define('PSAFS.view.admin.carBrand.CarBrandDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarBrandDetailDialog',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel'
	],


	useDefaultPadding: true,

	width: 500,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	autoForceMode: true,

	bind: {
		mode: '{detailDialogMode}',
		title: PSAFS.i18n.text.admin.carSegment.detail.title.DETAIL_TITLE + '{modeTitle}'
	},

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'carBrandDetailData',
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onCarBrandDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{carBrandDetailDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onCarBrandEditClick',
				bind: {
					modeBehavior: '{carBrandDetailModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onCarBrandDetailSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCarBrandCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCarBrandDetailDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			margin: '5 0 0 0',
			labelWidth: 120
		},
		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.CAR_BRAND_ID,
				metadata: PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel.metadata.carBrandCode,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.NAME,
				metadata: PSAFS.modelGen.admin.carbrand.CarBrandDetailOTOModel.metadata.carBrandName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			}
		]
	}
});