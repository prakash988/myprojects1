/**
 * Abstract View
 *
 * @author bretislav.kindl
 * @since 08.08.2022
 */
Ext.define('PSAFS.component.AbstractView', {
	extend: 'Ext.Panel',
	alias: 'widget.psafsAbstractView',

	requires: [
		'Ext.layout.VBox'
	],

	config: {
		showBackButton: false
	},

	cls: 'template-panel-cls',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	scrollable: 'y',

	initialize: function () {
		let me = this;
		this.callParent(arguments);

		if(this.getShowBackButton()){
			this.add({
				xtype: 'toolbar',
				docked: 'bottom',
				layout:{
					pack: 'center'
				},
				items: [
					{
						xtype: 'button',
						iconAlign: 'left',
						iconCls: 'fa fa-angle-left',
						ui: 'back',
						text: 'Go Back',
						handler: function() {
							if (me.hasListener('backevent')) {
								me.fireEvent('backevent');
							}
						}
					}
				]
			})
		}
	},


});