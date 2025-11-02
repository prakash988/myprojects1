/**
 * This class has originated as a helper for the localization process. The `define` in here solves require issues for the various lang bundles.
 * First, the namespace of `i18n` gets stored into a local variable. The `define` overrides this namespace. Then the namespace gets restored.
 * Make sure you include all requested locale bundles in the `require` directive, starting with the `default` one!
 *
 * @author petr.darbujan
 * @since 30.06.2017
 */
PSAFS._i18n = PSAFS.i18n;

//noinspection MismatchedClassNameInspection,RequiresInspection
Ext.define('PSAFS.i18n', {
	// The order is VERY important!
	// - Always make sure all generated files are required before any app components.
	// - The default localization bundle has to be required before any of those more specific.
	requires: [
		'PSAFS.lang.default',
		//'PSAFS.lang.de',
		// 'PSAFS.lang.en',
		// 'PSAFS.lang.de_DE_C',
		// 'PSAFS.lang.de_DE_P',
		// 'PSAFS.lang.de_DE_D',
		// 'PSAFS.lang.en_GB_C',
		// 'PSAFS.lang.en_GB_P',
		// 'PSAFS.lang.en_GB_D',
		// 'BC.i18n.Localizator'
	]
});

PSAFS.i18n = PSAFS._i18n || {};
delete PSAFS._i18n;

// LOCALIZATION SETUP
// It needs to be done after Ext is loaded but before components are processed.
EXT.i18n.Localizator.initContext('PSAFS');
// BC.Locale is rendered into the .jsp
//noinspection JSUnresolvedVariable, JSUnresolvedFunction
EXT.i18n.Localizator.setLocale(EXT.Locale);