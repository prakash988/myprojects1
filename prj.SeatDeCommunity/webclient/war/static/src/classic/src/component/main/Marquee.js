/**
 * Marquee component.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.component.main.Marquee', {
	extend: 'Ext.Component',
	alias: 'widget.sdscMarquee',

	autoEl: 'marquee',

	// height: 20,
	padding: '3 0',

	cls: 'sdsc-marquee',

	bind: {
		hidden: '{!marqueeText}',
		html: '{marqueeText}'
	}
});