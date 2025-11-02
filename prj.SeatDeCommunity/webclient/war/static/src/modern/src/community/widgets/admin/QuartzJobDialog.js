/**
 *
 * @author simon.kohout
 * @since 17.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscQuartzJobDialog',

	requires: [
		'BC.Button',
		'BC.field.Checkbox',
		'BC.field.NumberField',
		'BC.field.TextArea',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BCQRZ.i18n',
		'BCQRZ.modelGen.job.QuartzJobDetailOTOModel'
	],

	viewModel: { type: 'sdscQuartzJobDialogViewModel' },
	controller: 'sdscQuartzJobDialogController',

	modal: true,

	title: BCQRZ.i18n.text.KEY4,

	width: 550,

	listeners: {
		show: 'onShow'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			buttons: [
				{
					iconCls: 'fa fa-bolt',
					text: BCQRZ.i18n.text.KEY13,
					ui: 'action round',
					handler: 'onExecuteQuartzJob',
					bind: {
						permissionLevel: '{quartzJobDetailRecord.' + BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.quartzJobExecutionPermissionLevel.name + '}'
					}
				},
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onSave',
					bind: {
						permissionLevel: '{quartzJobDetailRecord.' + BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.quartzJobModificationPermissionLevel.name + '}'
					}
				}),
				BC.Button.createButtonCancel({
					ui: 'action round grey',
					handler: 'oncCancel'
				})
			],
			defaults: {
				xtype: 'bcTextField',
				labelAlign: 'left',
				readOnly: true
			},
			items: [
				{
					label: BCQRZ.i18n.text.KEY3,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.jobName
				},
				{
					label: BCQRZ.i18n.text.KEY,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.jobGroup
				},
				{
					xtype: 'bcCheckBox',
					isFormField: false,
					label: BCQRZ.i18n.text.KEY6,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.jobActive
				},
				{
					xtype: 'bcNumberField',
					label: BCQRZ.i18n.text.KEY11,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.priority
				},
				{
					label: BCQRZ.i18n.text.KEY7,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.cronExpression,
					readOnly: false
				},
				{
					xtype: 'bcTextArea',
					label: BCQRZ.i18n.text.KEY8,
					labelAlign: 'top',
					height: 150,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.jobDescription
				},
				{
					xtype: 'bcTextArea',
					label: BCQRZ.i18n.text.KEY1,
					labelAlign: 'top',
					height: 150,
					metadata: BCQRZ.modelGen.job.QuartzJobDetailOTOModel.metadata.jobData
				}
			]
		}
	]
});