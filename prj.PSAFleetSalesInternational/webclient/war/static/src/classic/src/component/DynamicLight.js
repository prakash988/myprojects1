/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 30.10.2020
 */
Ext.define('PSAFS.component.DynamicLight', {
	extend: 'Ext.Component',
	alias: 'widget.psafsDynamicLight',

	config: {
		color: 'gray'
	},

	cls: 'psafs-dynamic-light',
	defaultBindProperty: 'color',

	updateColor: function (newValue, oldValue) {
		if (this.rendered) {
			this.getEl().dom.style['background-color'] = newValue || 'transparent';
		}
	}

});