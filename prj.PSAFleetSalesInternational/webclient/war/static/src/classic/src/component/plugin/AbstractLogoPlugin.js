/**
 * Market Logo Plugin
 *
 * @author priyanka.khatawate
 * @since 18-11-2020
 */
Ext.define('PSAFS.component.plugin.AbstractLogoPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.psafsAbstractLogoPlugin',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.VBox',
	],

	config: {
		bindToRecordName: null
	},

	onViewReady: function () {
		const me = this,
			resolveLogoContainer = me.resolveLogoContainer();

		resolveLogoContainer.add(me.createLogoItems());
	},

	resolveLogoContainer() {
		let container = this.getCmp().down('#logoContainer');
		if (container) {
			return container;
		}

		container = this.getCmp().add({
			xtype: 'container',
			itemId: 'logoContainer',
			layout: {
				type: 'vbox',
			},
			defaults: {
				xtype: 'box',
				width: 50,
			},
			maxWidth: 50
		});

		return container;
	},

	createLogoItems: function () {
		/* override */
	},

	init: function (boundlist) {
		boundlist.on({ afterrender: { fn: this.onViewReady, scope: this, single: true } });
	}

});