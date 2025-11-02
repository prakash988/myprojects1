/**
 * ContactPersonsTab
 *
 * @author Sreeraj Rajappan
 * @since 08-03-2018
 */
Ext.define('PSAFS.view.customerUser.person.ContactPersonsTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsContactPersonsTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'Ext.container.Container',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.SystemContactPersonOTOModel',
		'PSAFS.view.customerUser.person.ContactPersonsTabController',
		'PSAFS.view.customerUser.person.ContactPersonsTabViewModel'
	],

	viewModel: { type: 'psafsContactPersonsTabViewModel' },
	controller: /*  */ 'psafsContactPersonsTabController',

	listeners: {
		render: 'onRefresh'
	},

	getContactPersonFormPanel: function () {
		return {
			xtype: 'bcFormPanel',
			layout: 'vbox',
			width: 250,
			margin: '30 0 0 30',
			bodyStyle: 'background-color:#F2F2F2;',
			defaults: {
				xtype: 'bcDisplayField',
				height: 14,
				labelWidth: 50,
				margin: '3 0',
				fieldCls: 'person-box-text',
				labelStyle: 'font-size: 13px'
			},
			items: [
				{
					metadata: PSAFS.modelGen.system.SystemContactPersonOTOModel.metadata.displayName,
					cls:'field-with-no-label',
					renderer: function (value) {
						return '<strong>' + value + '</strong>'
					}
				},
				{
					cls:'field-with-no-label',
					metadata: PSAFS.modelGen.system.SystemContactPersonOTOModel.metadata.jobName
				},
				{
					fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
					metadata: PSAFS.modelGen.system.SystemContactPersonOTOModel.metadata.phone
				},
				{
					fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
					metadata: PSAFS.modelGen.system.SystemContactPersonOTOModel.metadata.fax
				},
				{
					cls:'field-with-no-label',
					metadata: PSAFS.modelGen.system.SystemContactPersonOTOModel.metadata.email,
					renderer: function (value) {
						if (!Ext.isEmpty(value)) {
							value = Ext.String.format("<a href='#' onClick='window.location=\"mailto:{0}\"'>{1}</a>", value, value);
						}
						return value;
					}
				}
			]
		};
	},

	title: PSAFS.i18n.text.system.contactperson.title.CONTACTPERSON,

	items: [
		{
			xtype: 'container',
			padding: '0 10',
			autoScroll: true,
			layout: {
				type: 'table',
				columns: 2
			},
			reference: 'contactPersonsColumnHolder'
		}
	]
});