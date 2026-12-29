# coding: utf-8

import sys
from setuptools import setup, find_packages

NAME = "swagger_server"
VERSION = "1.0.0"
# To install the library, run the following
#
# python setup.py install
#
# prerequisite: setuptools
# http://pypi.python.org/pypi/setuptools

REQUIRES = [
    "connexion",
    "swagger-ui-bundle>=0.0.2"
]

setup(
    name=NAME,
    version=VERSION,
    description="ML Model Registry API",
    author_email="",
    url="",
    keywords=["Swagger", "ML Model Registry API"],
    install_requires=REQUIRES,
    packages=find_packages(),
    package_data={'': ['swagger/swagger.yaml']},
    include_package_data=True,
    entry_points={
        'console_scripts': ['swagger_server=swagger_server.__main__:main']},
    long_description="""\
    API REST d&#x27;un registre de modèles de Machine Learning.  **Versionnement** : dans l&#x27;URI (&#x60;/api/v1/...&#x60;, &#x60;/api/v2/...&#x60;) ou avec l&#x27;en-tête &#x60;X-API-Version: 1|2&#x60; sur &#x60;/api/...&#x60; (défaut : 2). La v2 ajoute les liens HATEOAS, la recherche, les filtres, le tri et l&#x27;offset.  **Négociation de contenu** : &#x60;Accept: application/json&#x60; (défaut), &#x60;text/csv&#x60;, &#x60;application/xml&#x60;, avec coefficients q.  **Compression** : &#x60;Accept-Encoding: gzip, deflate&#x60; avec coefficients q.  **Cache** : &#x60;Cache-Control&#x60;, &#x60;ETag&#x60; / &#x60;If-None-Match&#x60; (304), &#x60;Vary&#x60;.  **Langue** : &#x60;Accept-Language: fr|en&#x60; ou &#x60;?lang&#x3D;fr|en&#x60; (messages d&#x27;erreur et format des dates).  **Erreurs** : PARAMS_NOT_VALID, BODY_NOT_VALID, RESOURCE_NOT_FOUND, PATH_NOT_FOUND, SERVER_ERROR.
    """
)
