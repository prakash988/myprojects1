/**
 * Responsive Container
 *
 * @author bretislav.kindl
 * @since 14.10.2022
 */
Ext.define('PSAFS.component.ResponsiveContainer', {
	extend: 'Ext.Container',
	alias: 'widget.psafsResponsiveContainer',

	mixins: [
		'Ext.mixin.Responsive'
	],

	responsiveFormulas: {
		extra_small: 'width < 576',
		small: 'width >= 576 && width < 768',
		medium: 'width >= 768 && width < 992',
		large: 'width >= 992 && width < 1200',
		extra_large: 'width >= 1200'
	},

	items: [
		/* include child components here */
	]
});