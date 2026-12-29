# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.api_error import ApiError  # noqa: E501
from swagger_server.models.user_create_request import UserCreateRequest  # noqa: E501
from swagger_server.models.user_full import UserFull  # noqa: E501
from swagger_server.models.user_update_request import UserUpdateRequest  # noqa: E501
from swagger_server.test import BaseTestCase


class TestUsersController(BaseTestCase):
    """UsersController integration test stubs"""

    def test_create(self):
        """Test case for create

        Créer un utilisateur
        """
        body = UserCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_create1(self):
        """Test case for create1

        Créer un utilisateur
        """
        body = UserCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete(self):
        """Test case for delete

        Supprimer un utilisateur
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete1(self):
        """Test case for delete1

        Supprimer un utilisateur
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_evaluations(self):
        """Test case for evaluations

        Lister les évaluations publiées par un utilisateur
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users/{id}/evaluations'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_evaluations1(self):
        """Test case for evaluations1

        Lister les évaluations publiées par un utilisateur
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users/{id}/evaluations'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get(self):
        """Test case for get

        Consulter un utilisateur (données complètes)
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get1(self):
        """Test case for get1

        Consulter un utilisateur (données complètes)
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list(self):
        """Test case for list

        Lister les utilisateurs
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('organization', 'organization_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list1(self):
        """Test case for list1

        Lister les utilisateurs
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('organization', 'organization_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_models(self):
        """Test case for models

        Lister les modèles d'un utilisateur
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('tag', 'tag_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users/{id}/models'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_models1(self):
        """Test case for models1

        Lister les modèles d'un utilisateur
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('tag', 'tag_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users/{id}/models'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_update(self):
        """Test case for update

        Modifier partiellement un utilisateur
        """
        body = UserUpdateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/users/{id}'.format(id=789),
            method='PATCH',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_update1(self):
        """Test case for update1

        Modifier partiellement un utilisateur
        """
        body = UserUpdateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/users/{id}'.format(id=789),
            method='PATCH',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
