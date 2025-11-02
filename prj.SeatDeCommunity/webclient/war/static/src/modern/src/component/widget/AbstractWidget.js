/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 03.12.2018
 */
Ext.define('SDSC.component.widget.AbstractWidget', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscAbstractWidget',

	cls: 'widget-panel',

	//padding: "0 20 20 20",

	config: {
		widgetType: undefined,
		widgetContextData: undefined,
		viewParams: null,
		showLinkButton: false,
		linkButtonCallback: Ext.emptyFn,
		dialogList: []
	},

	constructor: function () {
		this.callParent(arguments);
		var me = this;

		this.on('add', function (abstractWidget, item) {
			if (item.isXType('bcDialogWindow', false)) {
				item.boundingClientRect = item.el.dom.getBoundingClientRect();
				me.getDialogList().push(item);

				item.on('destroy', function(){
					var removeIndex = me.getDialogList().map(function(item) { return item.id; })
						.indexOf(item.id);

					if (Ext.isNumber(removeIndex)){
						me.getDialogList().splice(removeIndex, 1);
					}
				})
			}
		});

		if (this.getShowLinkButton()) {
			this.setTools([
				{
					type: 'link',
					hidden: true,
					bind: {
						hidden: '{linkButtonHidden}'
					},
					callback: this.linkButtonCallback
				}
			])
		}
	}
});