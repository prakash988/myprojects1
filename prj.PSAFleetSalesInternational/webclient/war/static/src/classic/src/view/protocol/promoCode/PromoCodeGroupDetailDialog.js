/**
 * PromoCodeGroupDetailDialog
 *
 * @author priyanka.khatawate
 * @since 11-09-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeGroupDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsPromoCodeGroupDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel'
	],

	width: 400,

	useDefaultPadding: true,

	constrain: true,
	modal: true,

	closable: false,

	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,

	bind: {
		mode: '{dialogMode}',
		title: PSAFS.i18n.text.PROMO_CODE_GROUP + '{modeTitle}'
	},
	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'dialogData',
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{promoCodeGroupDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					behavior: '{promoCodeGroupModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 110,
			align: 'left',
			margin: '3 0 0 0'
		},
		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.NAME,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel.metadata.promoCodeGroupName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.ACTIVE,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel.metadata.active,
				allowBlank: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly
			}]
	}
});
