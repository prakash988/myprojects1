/**
 *
 * @author adam.dressler
 * @since 19.02.2019
 */
Ext.define('SDSC.community.widgets.member.tocNotification.TocNotificationWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTocNotificationWidget',

	requires: [
		'BC.component.DialogWindow',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.util.Base64',
		'SDSC.i18n',
		'SDSC.utils.DepartmentUtils'
	],

	//height: 600,

	config: {
		termsAndConditionDialogShown: true
	},

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.TOC_NOTIFICATION.name,

	layout: {
		type: 'hbox',
		align: 'fit'
	},
	items: [
		{
			xtype: 'container',
			layout: 'vbox',
			cls: SDSC.utils.DepartmentUtils.getDepartmentUI('homepage-welcome'),
			width: 300,
			height: 400,
			margin: '0 25 0 25'
		},
		{
			xtype: 'container',
			cls: 'default-margin',
			flex: 1,
			items: [
				{
					cls: 'x-panelheader-body-el',
					html: '<div class="x-paneltitle" style="color: #a3a2a2"> ' + SDSC.i18n.text.tocnotification.TITLE + '</div><br/>'
				},
				{
					xtype: 'container',
					style: 'display: contents',
					margin: '0 25 0 0',
					html: SDSC.i18n.text.tocnotification.TEXT
				},
				{
					xtype: 'container',
					layout: 'hbox',
					padding: '20 25 0 0',
					items: [
						{
							flex: 1
						},
						{
							xtype: 'button',
							ui: 'action round',
							text: SDSC.i18n.text.HIER_REGISTRIEREN,
							handler: function () {
								var memberId = this.lookupViewModel().get('userSessionInfo.userId');
								this.lookupController().redirectTo('participation/' + Ext.util.Base64.encode(Ext.JSON.encode({
									memberId: memberId
								})), true);
							}
						}
					]
				}
			]
		}
	]
});
